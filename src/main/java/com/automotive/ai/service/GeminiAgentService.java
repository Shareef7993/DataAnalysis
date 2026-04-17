package com.automotive.ai.service;

import com.automotive.ai.connector.DbConnector;
import com.automotive.ai.hints.TableHints;
import com.automotive.ai.loader.SchemaLoader;
import com.automotive.ai.model.*;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * GeminiAgentService — Java port of gemini_agent.py
 *
 * Full pipeline:
 *   question → tables → workshop mode → SQL → results → viz config → friendly message
 */
@Slf4j
@Service
public class GeminiAgentService {

    private final GeminiClient geminiClient;
    private final SchemaLoader schemaLoader;
    private final DbConnector dbConnector;
    private final TableHints tableHints;
    private final ObjectMapper objectMapper = new ObjectMapper();

    private int workshopId = 11376;

    // ── Keyword lists ─────────────────────────────────────────────────────────

    private static final List<String> BACKUP_KEYWORDS = List.of(
        "backup", "archive", "temp", "tmp", "old", "copy", "bak", "staging", "hist");

    private static final List<String> TICKET_KEYWORDS = List.of(
        "jobcard", "job card", "ticket", "service ticket", "sales",
        "invoice", "billing", "repair", "service", "customer");

    private static final List<String> STOCK_KEYWORDS = List.of(
        "stock", "dead stock", "purchase", "inward", "parts", "inventory",
        "bumper", "engine oil", "tyre", "battery", "filter", "brake",
        "clutch", "suspension", "wheel", "alignment");

    private static final List<String> PARTS_SALE_KEYWORDS = List.of(
        "parts sold", "sold parts", "part sales", "parts revenue",
        "parts were sold", "sales of parts");

    // ── Per-table schema cache ────────────────────────────────────────────────
    private final Map<String, String> schemaCache = new HashMap<>();

    // ── Known ignored tables ──────────────────────────────────────────────────
    private String ignoredTablesStr = "ignored.tables";

    private Set<String> getIgnoredTables() {
        if (ignoredTablesStr == null || ignoredTablesStr.isBlank()) return Set.of();
        return Arrays.stream(ignoredTablesStr.split(","))
            .map(String::trim).collect(Collectors.toSet());
    }

    public GeminiAgentService(GeminiClient geminiClient, SchemaLoader schemaLoader,
                               DbConnector dbConnector, TableHints tableHints) {
        this.geminiClient = geminiClient;
        this.schemaLoader = schemaLoader;
        this.dbConnector = dbConnector;
        this.tableHints = tableHints;
    }

    // ── Public initialise ─────────────────────────────────────────────────────

    public void initialise() {
        log.info("[GeminiAgent] Initialising — loading MD files...");
        schemaLoader.loadSchema();
        SchemaStats stats = schemaLoader.getStats();
        log.info("[GeminiAgent] Ready — {} tables, {} with WorkshopId, {} bridge patterns",
            stats.getTotalTables(), stats.getWorkshopTables(), stats.getBridgePatterns());
        log.info("[GeminiAgent] DB will only be hit for actual data queries (runQuery)");
    }

    // ── Main pipeline ─────────────────────────────────────────────────────────

    public AskResponse ask(String userQuestion) {
        try {
            log.info("\n{}", "=".repeat(60));
            log.info("[Ask] Question: {}", userQuestion);

            // 1. Table list from SchemaLoader (tables.md) — no DB
            List<String> allTables = new ArrayList<>(schemaLoader.getTableList());
            Set<String> ignored = getIgnoredTables();
            allTables.removeAll(ignored);
            log.info("[Ask] Tables after blocklist: {}", allTables.size());

            // 2. Classify intent
            String intent = classifyQuestion(userQuestion);
            log.info("[Ask] Intent: {}", intent);

            // 3. Gemini selects 4 tables
            List<String> relevantTables = identifyRelevantTables(userQuestion, allTables, intent);

            // 4. Remove backup/archive tables
            String qLower = userQuestion.toLowerCase();
            boolean asksForBackup = BACKUP_KEYWORDS.stream().anyMatch(qLower::contains);
            if (!asksForBackup) {
                List<String> before = new ArrayList<>(relevantTables);
                relevantTables = relevantTables.stream()
                    .filter(t -> BACKUP_KEYWORDS.stream().noneMatch(kw -> t.toLowerCase().contains(kw)))
                    .collect(Collectors.toList());
                Set<String> removed = new HashSet<>(before);
                removed.removeAll(new HashSet<>(relevantTables));
                if (!removed.isEmpty()) log.info("[Ask] Backup filter removed: {}", removed);
            }

            // 5. Keyword override
            relevantTables = applyKeywordTableOverride(intent, relevantTables, allTables);
            log.info("[Ask] Final tables: {}", relevantTables);

            // 6. Resolve WorkshopId mode (MD-based, zero DB hits)
            WorkshopMode workshopMode = resolveWorkshopMode(relevantTables);
            log.info("[Ask] Workshop mode: {}", workshopMode.getMode());

            // 7. Schema — from SchemaLoader, no DB
            List<String> tablesForSchema = new ArrayList<>(relevantTables);
            if (List.of("mapped", "mapped_deep").contains(workshopMode.getMode())) {
                for (String t : workshopMode.getMappedTables()) {
                    if (!tablesForSchema.contains(t)) tablesForSchema.add(t);
                }
            }
            if (tablesForSchema.size() > 6) tablesForSchema = tablesForSchema.subList(0, 6);
            String schema = getCachedSchema(tablesForSchema);

            // 8. Generate SQL + execute (ONLY DB hit in the pipeline)
            QueryResult queryResult = generateSqlWithRetry(
                userQuestion, schema, relevantTables, tablesForSchema, workshopMode, intent, 2);
            

            // 9. Viz config
            VizConfig vizConfig = identifyVizFields(
                userQuestion, queryResult.getColumns(), queryResult.getRows());

            // 10. Friendly message
            String message = isPrediction(userQuestion)
            	    ? generateFriendlyMessage(userQuestion, queryResult.getColumns(), queryResult.getRows())
            	    : null;

            log.info("[Ask] Done — {} rows", queryResult.getRows().size());
            log.info("{}\n", "=".repeat(60));

            return AskResponse.builder()
                .success(true)
                .question(userQuestion)
                .relevantTables(relevantTables)
                .workshopMode(workshopMode.getMode())
                .sql(queryResult.getSql())
                .columns(queryResult.getColumns())
                .rows(queryResult.getRows())
                .message(message)
                .vizConfig(vizConfig)
                .build();

        } catch (Exception e) {
            log.error("[Ask] Pipeline failed", e);
            return AskResponse.builder()
                .success(false)
                .question(userQuestion)
                .sql("")
                .error(e.getMessage())
                .build();
        }
    }

    // ── Step 0: Classify intent ───────────────────────────────────────────────

    public String classifyQuestion(String question) {
        String q = question.toLowerCase();
        if (PARTS_SALE_KEYWORDS.stream().anyMatch(q::contains)) return "parts_sale";
        boolean hasTicket = TICKET_KEYWORDS.stream().anyMatch(q::contains);
        boolean hasStock  = STOCK_KEYWORDS.stream().anyMatch(q::contains);
        if (hasTicket && !hasStock) return "ticket";
        if (hasStock  && !hasTicket) return "stock";
        return "general";
    }

    // ── Step 1: Identify relevant tables ─────────────────────────────────────

    private List<String> identifyRelevantTables(String question, List<String> allTables,
                                                  String intent) {
        String intentHint = switch (intent) {
            case "ticket"     -> "TICKET/SALES/JOBCARD query. Primary table: [dbo].[ved_ServiceTicket].";
            case "stock"      -> "STOCK/PARTS/INVENTORY query. Primary table: [dbo].[autorox_stock_list].";
            case "parts_sale" -> "PARTS SOLD query. Primary tables: [dbo].[ved_ServiceTicket], [dbo].[vedJobCardPartsInfoId_id], [dbo].[autorox_stock_list].";
            default           -> "Pick the most relevant tables for this question.";
        };

        String tablesMd = schemaLoader.getTablesMarkdownContent();

        String prompt = """
            You are a database assistant for an automotive workshop system (PACT2C).

            INTENT: %s

            Below is the full list of available tables with their columns.
            Tables marked with 🔑 have a WorkshopId column directly.
            Catalog schema tables are reference/lookup data — skip them for transaction queries.

            === AVAILABLE TABLES (tables.md) ===
            %s
            === END OF TABLES ===

            User question: %s

            RULES:
            - Return ONLY a valid JSON array of EXACTLY the table full names from the list above
            - Pick 4 tables maximum (usually 2-3 is enough)
            - NEVER invent or modify table names — copy exactly as shown (e.g. [dbo].[ved_ServiceTicket])
            - NEVER pick backup/archive/temp/staging tables unless user explicitly asks
            - Prefer tables marked 🔑 (have WorkshopId) for transaction data
            - Return ONLY the JSON array — no explanation, no markdown

            Example: ["[dbo].[ved_ServiceTicket]", "[dbo].[vehicle_master]"]
            """.formatted(intentHint, tablesMd, question);

        try {
            String raw = geminiClient.generateContent(prompt);
            raw = cleanJsonResponse(raw);
            List<String> tables = objectMapper.readValue(raw, new TypeReference<>() {});
            List<String> valid = tables.stream()
                .filter(allTables::contains)
                .collect(Collectors.toList());
            log.info("[TableSelect] Gemini picked: {}", valid);
            return valid.isEmpty() ? allTables.subList(0, Math.min(3, allTables.size())) : valid;
        } catch (Exception e) {
            log.warn("[TableSelect] Parse failed: {}", e.getMessage());
            return allTables.subList(0, Math.min(3, allTables.size()));
        }
    }

    // ── Step 1b: Keyword override ─────────────────────────────────────────────

    private List<String> applyKeywordTableOverride(String intent,
                                                    List<String> relevantTables,
                                                    List<String> allTables) {
        String T_TICKET    = "[dbo].[ved_ServiceTicket]";
        String T_STOCK     = "[dbo].[autorox_stock_list]";
        String T_INWARD    = "[dbo].[autorox_inward]";
        String T_JC_PARTS  = "[dbo].[vedJobCardPartsInfoId_id]";
        String T_STOCK_ISS = "[dbo].[autorox_stock_issue_to_jc]";

        List<String> result = new ArrayList<>(relevantTables);

        switch (intent) {
            case "parts_sale" -> {
                List<String> forced = new ArrayList<>();
                for (String t : List.of(T_TICKET, T_JC_PARTS, T_STOCK_ISS, T_STOCK)) {
                    if (allTables.contains(t)) forced.add(t);
                }
                for (String t : relevantTables) {
                    if (!forced.contains(t)) forced.add(t);
                }
                result = forced.subList(0, Math.min(5, forced.size()));
                log.debug("[KeywordOverride] parts_sale → {}", result);
            }
            case "ticket" -> {
                if (allTables.contains(T_TICKET) && !result.contains(T_TICKET)) {
                    result.add(0, T_TICKET);
                } else if (allTables.contains(T_TICKET) && !result.get(0).equals(T_TICKET)) {
                    result.remove(T_TICKET);
                    result.add(0, T_TICKET);
                }
                if (result.size() > 5) result = result.subList(0, 5);
            }
            case "stock" -> {
                List<String> forced = new ArrayList<>();
                for (String t : List.of(T_STOCK, T_INWARD)) {
                    if (allTables.contains(t)) forced.add(t);
                }
                for (String t : relevantTables) {
                    if (!forced.contains(t)) forced.add(t);
                }
                result = forced.subList(0, Math.min(5, forced.size()));
                log.debug("[KeywordOverride] stock → {}", result);
            }
        }
        return result;
    }

    // ── Step 2: Resolve workshop mode ─────────────────────────────────────────

    public WorkshopMode resolveWorkshopMode(List<String> relevantTables) {
        log.debug("Step 0 🔍 Checking catalog/reference tables (MD-based)...");
        Map<String, Boolean> refResults = new HashMap<>();
        for (String t : relevantTables) {
            refResults.put(t, schemaLoader.isReferenceTable(t));
        }
        boolean allReference = refResults.values().stream().allMatch(v -> v);

        if (allReference) {
            log.debug("Step 0 ⏭️  All Catalog tables — skipping WorkshopID mapping");
            return WorkshopMode.builder()
                .mode("no_workshop")
                .tablesWithWorkshop(List.of())
                .mappedTables(List.of())
                .build();
        }

        List<String> nonRef = relevantTables.stream()
            .filter(t -> !refResults.getOrDefault(t, false))
            .collect(Collectors.toList());
        log.debug("Step 0 ✅ dbo tables detected: {}", nonRef);

        // Step 1 — direct check from SchemaLoader
        List<String> tablesWithWorkshop = schemaLoader.checkWorkshopColumn(relevantTables);
        if (!tablesWithWorkshop.isEmpty()) {
            log.debug("Step 1 ✅ WorkshopID directly in: {}", tablesWithWorkshop);
            return WorkshopMode.builder()
                .mode("direct")
                .tablesWithWorkshop(tablesWithWorkshop)
                .mappedTables(List.of())
                .build();
        }

        // Step 2 — bridge table from relationships.md
        log.debug("Step 2 🔍 Searching for bridge table via relationships.md...");
        List<String> mappedTables = getWorkshopMappedTablesFromMd(relevantTables);
        if (!mappedTables.isEmpty()) {
            log.debug("Step 2 ✅ Bridge tables found: {}", mappedTables);
            return WorkshopMode.builder()
                .mode("mapped")
                .tablesWithWorkshop(List.of())
                .mappedTables(mappedTables)
                .build();
        }

        // Step 3 — deep search
        log.debug("Step 3 🔍 Deep search via relationships.md...");
        List<String> deepTables = getWorkshopMappedTablesFromMd(relevantTables);
        if (!deepTables.isEmpty()) {
            log.debug("Step 3 ✅ Deep mapped: {}", deepTables);
            return WorkshopMode.builder()
                .mode("mapped_deep")
                .tablesWithWorkshop(List.of())
                .mappedTables(deepTables)
                .build();
        }

        // Step 4 — default
        log.debug("Step 4 ⚠️  No WorkshopID found — defaulting to WorkshopId = {}", workshopId);
        return WorkshopMode.builder()
            .mode("no_workshop")
            .tablesWithWorkshop(List.of())
            .mappedTables(List.of())
            .build();
    }

    private List<String> getWorkshopMappedTablesFromMd(List<String> relevantTables) {
        List<String> allWsTables = schemaLoader.getWorkshopTablesList();
        if (allWsTables.isEmpty()) return List.of();

        List<String> relTableNames = relevantTables.stream()
            .map(t -> t.replace("[dbo].", "").replaceAll("[\\[\\]]", ""))
            .collect(Collectors.toList());

        String relationshipsMd = schemaLoader.getRelationshipsMarkdownContent();

        String prompt = """
            You are a database join expert for an automotive workshop system.

            Relevant tables selected for this query: %s

            Below is the WorkshopId relationship map. Find which table can JOIN
            to the relevant tables via shared columns.

            === RELATIONSHIPS.MD ===
            %s
            === END ===

            Task: identify at most 2 bridge tables from the relationships file that:
            1. Have WorkshopId directly
            2. Share a common FK column with one of the relevant tables

            Return ONLY a JSON array of full table names like ["[dbo].[ved_ServiceTicket]"].
            If none found: []
            """.formatted(relTableNames, relationshipsMd);

        try {
            String raw = geminiClient.generateContent(prompt);
            raw = cleanJsonResponse(raw);
            List<String> picks = objectMapper.readValue(raw, new TypeReference<>() {});
            List<String> valid = picks.stream()
                .filter(t -> allWsTables.contains(t) && !relevantTables.contains(t))
                .limit(2)
                .collect(Collectors.toList());
            log.debug("[Step2] Mapped bridge tables: {}", valid);
            return valid;
        } catch (Exception e) {
            log.warn("[Step2] MD bridge lookup failed: {}", e.getMessage());
            return List.of();
        }
    }

    // ── Step 3: Generate SQL ──────────────────────────────────────────────────

    private String buildWorkshopInstruction(WorkshopMode workshopMode) {
        return switch (workshopMode.getMode()) {
            case "direct" -> """
                WORKSHOP FILTER (mode=direct):
                - Tables that have WorkshopId directly: %s
                - You MUST add: WHERE <table_alias>.WorkshopId = %d
                - Include WorkshopId in SELECT
                """.formatted(workshopMode.getTablesWithWorkshop(), workshopId);

            case "mapped", "mapped_deep" -> """
                WORKSHOP FILTER (mode=%s):
                - Relevant tables do NOT have WorkshopId directly
                - Bridge tables that have WorkshopId: %s
                - JOIN one of these bridge tables using a shared FK column
                - Filter: WHERE <bridge_alias>.WorkshopId = %d
                - Include WorkshopId in SELECT
                - Use DISTINCT or GROUP BY if JOIN produces duplicates
                """.formatted(workshopMode.getMode(), workshopMode.getMappedTables(), workshopId);

            default -> """
                WORKSHOP FILTER (mode=no_workshop):
                - No WorkshopId column found in relevant tables
                - Apply default: WHERE WorkshopId = %d if any table has it
                - If truly no WorkshopId exists, omit the filter
                """.formatted(workshopId);
        };
    }

    private String generateSql(String userQuestion, String schema,
                                List<String> relevantTables,
                                List<String> tablesForSchema,
                                WorkshopMode workshopMode, String intent,
                                String previousError) {
        String domainRule = tableHints.getDomainRule(intent);
        List<String> extraTables = tablesForSchema.stream()
            .filter(t -> !relevantTables.contains(t))
            .collect(Collectors.toList());
        String extraLine = extraTables.isEmpty() ? "" :
            "Additional tables you may JOIN if needed: " + extraTables;

        String errorBlock = (previousError != null && !previousError.isBlank()) ? """
            ⚠️ PREVIOUS SQL ATTEMPT FAILED:
            %s

            Fix this error. Common causes:
            - Column name does not exist in the table (check schema)
            - Invalid JOIN condition
            - Ambiguous column name (add table alias)
            - Invented column names
            """.formatted(previousError) : "";

        String prompt = """
            You are an expert Microsoft SQL Server (T-SQL) query generator for an automotive workshop system.

            ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
            STEP 1 — SCHEMA
            ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
            %s

            ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
            STEP 2 — DOMAIN RULES
            ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
            %s

            ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
            STEP 3 — WORKSHOP FILTER
            ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
            %s

            ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
            STEP 4 — TABLES
            ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
            Primary tables: %s
            %s

            STRICT SQL RULES — follow every one:
            - Do NOT use SELECT * — name every column explicitly
            - Do NOT add TOP N — it is injected automatically
            - Do NOT add a semicolon at the end
            - Always use fully qualified names: [schema].[TableName] AS alias
            - Always use DISTINCT unless GROUP BY is already present
            - NEVER invent column names — use only what is in the schema above
            - For string matching: UPPER(col) LIKE '%%KEYWORD%%'
            - Every column in SELECT, JOIN, WHERE must exist in the schema
            - Same question asked multiple times MUST produce identical SQL

            ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
            STEP 5 — COLUMN SAFETY
            ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
            - Only use columns listed in the schema above
            - If unsure about a column name, omit it
            - ALWAYS alias every aggregated column: SUM(col) AS TotalQuantity, COUNT(*) AS TotalCount, AVG(col) AS AverageValue — never leave a calculated column without AS alias
            %s
            ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
            USER QUESTION: %s
            ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

            Return ONLY raw T-SQL. No explanation, no markdown, no backticks.
            """.formatted(
                schema, domainRule, buildWorkshopInstruction(workshopMode),
                relevantTables, extraLine, errorBlock, userQuestion);

        log.debug("[SQL] Generating (mode={}, intent={})...", workshopMode.getMode(), intent);
        String response = geminiClient.generateContent(prompt);
        String sql = cleanSqlResponse(response);
        log.info("[SQL] Generated:\n{}", sql);
        return sql;
    }

    private QueryResult generateSqlWithRetry(String userQuestion, String schema,
                                              List<String> relevantTables,
                                              List<String> tablesForSchema,
                                              WorkshopMode workshopMode, String intent,
                                              int maxRetries) {
        Exception lastError = null;
        String sql = null;

        for (int attempt = 0; attempt <= maxRetries; attempt++) {
            try {
                sql = generateSql(userQuestion, schema, relevantTables, tablesForSchema,
                    workshopMode, intent,
                    lastError != null ? lastError.getMessage() : null);

                QueryResult result = dbConnector.runQuery(sql);
                log.info("[SQL] Returned {} rows × {} columns",
                    result.getRows().size(), result.getColumns().size());
                return result;

            } catch (Exception e) {
                lastError = e;
                log.warn("[SQL] Attempt {}/{} FAILED: {}", attempt + 1, maxRetries + 1, e.getMessage());
                if (attempt == maxRetries) {
                    throw new RuntimeException(
                        "SQL generation failed after " + (maxRetries + 1) +
                        " attempts. Last error: " + e.getMessage() +
                        "\nLast SQL:\n" + sql, e);
                }
            }
        }
        throw new RuntimeException("Unexpected: retry loop exited without result");
    }

    // ── Step 4: Viz field identification ─────────────────────────────────────

    private VizConfig noChart() {
        return VizConfig.builder()
            .chartType("table")
            .xColumn(null).yColumn(null).colorColumn(null)
            .title("Query Results")
            .build();
    }

    public VizConfig identifyVizFields(String userQuestion,
                                        List<String> columns,
                                        List<List<Object>> rows) {
        if (rows == null || rows.isEmpty() || columns == null || columns.isEmpty()) {
            return noChart();
        }

        ColumnAnalysis analysis = analyseColumns(columns, rows);
        if (!analysis.isUsable()) return noChart();

        List<String> chartable = new ArrayList<>(analysis.getNumericCols());
        chartable.addAll(analysis.getTextCols());

        List<String> sampleRows = rows.stream().limit(5)
            .map(row -> {
                Map<String, Object> map = new LinkedHashMap<>();
                for (int i = 0; i < columns.size(); i++) map.put(columns.get(i), row.get(i));
                return map.toString();
            })
            .collect(Collectors.toList());

        String prompt = """
            You are a data visualization assistant for an automotive workshop system.

            User question: %s

            Columns returned: %s
            Chartable columns (use ONLY these for x/y): %s
            Numeric columns: %s
            Text/category columns: %s
            Skipped columns (IDs, single-value — NEVER use): %s

            Sample (5 rows): %s

            Chart guide:
            - "bar"       → category x, numeric y
            - "line"      → time/sequence x, numeric y
            - "pie"       → one category (≤10 values), one numeric
            - "scatter"   → two numeric columns
            - "histogram" → one numeric column
            - "table"     → if no suitable chart

            Rules:
            - x_column and y_column must come from chartable columns
            - NEVER use WorkshopId as x or y
            - If fewer than 2 chartable columns → return "table"

            Return ONLY JSON (no markdown):
            {"chart_type":"bar","x_column":"col","y_column":"col","color_column":null,"title":"Chart Title"}
            """.formatted(
                userQuestion, columns, chartable,
                analysis.getNumericCols(), analysis.getTextCols(),
                analysis.getIdCols(), sampleRows);

        try {
            String raw = geminiClient.generateContent(prompt);
            raw = cleanJsonResponse(raw);
            VizConfig viz = objectMapper.readValue(raw, VizConfig.class);

            viz.setXColumn(safeCol(viz.getXColumn(), columns, analysis.getIdCols()));
            viz.setYColumn(safeCol(viz.getYColumn(), columns, analysis.getIdCols()));
            viz.setColorColumn(safeCol(viz.getColorColumn(), columns, analysis.getIdCols()));

            if (!"table".equals(viz.getChartType()) &&
                (viz.getXColumn() == null || viz.getYColumn() == null)) {
                return noChart();
            }

            log.debug("[Viz] Config: {}", viz);
            return viz;

        } catch (Exception e) {
            log.warn("[Viz] Failed: {}", e.getMessage());
            return noChart();
        }
    }

    private String safeCol(String val, List<String> columns, List<String> idCols) {
        if (val == null || val.isBlank()) return null;
        if (!columns.contains(val) || idCols.contains(val)) return null;
        return val;
    }

    // ── Step 5: Friendly message ──────────────────────────────────────────────

 // METHOD 1 — Helper to detect prediction questions
    private boolean isPrediction(String question) {
        String q = question.toLowerCase();
        List<String> keywords = List.of(
            "forecast", "predict", "prediction", "next month", "next week", "next quarter",
            "expected", "future", "stock", "demand", "trend", "will be", "how many will",
            "should i", "maintain", "likely", "projection", "estimate", "anticipate",
            "upcoming", "plan for", "prepare", "what to order", "how much to order"
        );
        return keywords.stream().anyMatch(q::contains);
    }

    // METHOD 2 — Generates the friendly message
    private String generateFriendlyMessage(String question, List<String> columns,
                                            List<List<Object>> rows) {
        if (rows == null || rows.isEmpty()) return null;
        List<Map<String, Object>> sampleData = rows.stream().limit(5).map(row -> {
            Map<String, Object> map = new LinkedHashMap<>();
            for (int i = 0; i < columns.size(); i++) map.put(columns.get(i), row.get(i));
            return map;
        }).collect(Collectors.toList());

        String prompt = """
            You are a friendly automotive workshop assistant.
            The user asked: "%s"
            The data returned has %d rows with columns: %s
            Sample data: %s
            Write a SHORT (1-2 sentence) friendly plain-English summary of what the data shows.
            No markdown, no bullet points, just a natural sentence.
            """.formatted(question, rows.size(), columns, sampleData);
        try {
            return geminiClient.generateContent(prompt).strip();
        } catch (Exception e) {
            log.warn("[Message] Friendly message generation failed: {}", e.getMessage());
            return null;
        }
    }

    // METHOD 3 — Call this from your main service method
//    String message = isPrediction(userQuestion)
//    	    ? generateFriendlyMessage(userQuestion, queryResult.getColumns(), queryResult.getRows())
//    	    : null;
    // ── Column analysis ───────────────────────────────────────────────────────

    private ColumnAnalysis analyseColumns(List<String> columns, List<List<Object>> rows) {
        List<String> numeric = new ArrayList<>();
        List<String> text    = new ArrayList<>();
        List<String> id      = new ArrayList<>();
        int totalRows = rows.size();

        for (int i = 0; i < columns.size(); i++) {
            String col = columns.get(i);
            int finalI = i;
            List<Object> values = rows.stream()
                .map(r -> r.get(finalI))
                .filter(Objects::nonNull)
                .collect(Collectors.toList());

            if (values.isEmpty()) { id.add(col); continue; }

            Set<String> unique = values.stream().map(Object::toString).collect(Collectors.toSet());
            if (unique.size() <= 1) { id.add(col); continue; }

            try {
                List<Double> nums = values.stream()
                    .map(v -> Double.parseDouble(v.toString()))
                    .collect(Collectors.toList());
                boolean isId = Pattern.compile("\\bid\\b|id$|_id$", Pattern.CASE_INSENSITIVE)
                    .matcher(col).find()
                    && nums.stream().allMatch(v -> v == Math.floor(v));
                if (isId) id.add(col); else numeric.add(col);
            } catch (NumberFormatException e) {
                if (unique.size() <= totalRows * 0.8) text.add(col); else id.add(col);
            }
        }

        boolean usable = (text.size() >= 1 && numeric.size() >= 1) || numeric.size() >= 2;
        log.debug("[Viz] numeric={}, text={}, skip={}, usable={}", numeric, text, id, usable);
        return new ColumnAnalysis(numeric, text, id, usable);
    }

    // ── Schema cache ──────────────────────────────────────────────────────────

    private String getCachedSchema(List<String> tableNames) {
        List<String> missing = tableNames.stream()
            .filter(t -> !schemaCache.containsKey(t))
            .collect(Collectors.toList());

        for (String t : missing) {
            schemaCache.put(t, schemaLoader.getSchemaForTables(List.of(t)));
        }
        return tableNames.stream()
            .filter(schemaCache::containsKey)
            .map(schemaCache::get)
            .collect(Collectors.joining("\n\n"));
    }

    // ── String helpers ────────────────────────────────────────────────────────

    private String cleanJsonResponse(String raw) {
        return raw.replaceAll("```(?:json)?", "").replaceAll("```", "").strip();
    }

    private String cleanSqlResponse(String raw) {
        return raw.replaceAll("```(?:sql)?", "").replaceAll("```", "").strip();
    }
}