package com.automotive.ai.loader;

import com.automotive.ai.model.SchemaStats;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * SchemaLoader — Java port of schema_loader.py
 *
 * Parses tables.md, relationships.md, scripts.md at startup.
 * After load: zero DB hits for schema/table/WorkshopId lookups.
 */
@Slf4j
@Component
public class SchemaLoader {

    
    private String tablesMdPath = "tables.md";

    
    private String relationshipsMdPath = "relationships.md";

    
    private String scriptsMdPath = "scripts.md";

    // ── In-memory indexes ─────────────────────────────────────────────────────
    private final List<String> tableList = new ArrayList<>();
    private final Map<String, String> tableSchema = new HashMap<>();
    private final Set<String> workshopTables = new HashSet<>();
    private final Set<String> catalogTables = new HashSet<>();
    private final Map<String, String> bridgePatterns = new LinkedHashMap<>();

    private final AtomicBoolean loaded = new AtomicBoolean(false);

    // ── Main entry point ──────────────────────────────────────────────────────

    public synchronized void loadSchema() {
        if (loaded.get()) return;

        log.info("[SchemaLoader] Loading from working directory...");

        Path tablesPath = resolveFile(tablesMdPath);
        Path relPath = resolveFile(relationshipsMdPath);

        if (!Files.exists(tablesPath)) {
            throw new IllegalStateException(
                "tables.md not found at " + tablesPath + ". Generate it first.");
        }
        if (!Files.exists(relPath)) {
            throw new IllegalStateException(
                "relationships.md not found at " + relPath + ". Generate it first.");
        }

        loadTablesMd(tablesPath);

        Path scriptsPath = resolveFile(scriptsMdPath);
        if (Files.exists(scriptsPath)) {
            loadScriptsMdSchema(scriptsPath);
        } else {
            log.warn("[SchemaLoader] scripts.md not found — using tables.md columns only");
        }

        loadRelationshipsMd(relPath);

        loaded.set(true);
        log.info("[SchemaLoader] Ready — {} tables, {} with WorkshopId, {} bridge patterns",
            tableList.size(), workshopTables.size(), bridgePatterns.size());
        log.info("[SchemaLoader] Zero DB hits needed for schema/table/WorkshopId lookups");
    }

    private Path resolveFile(String pathStr) {
        Path p = Paths.get(pathStr);
        if (p.isAbsolute()) return p;
        // Try working directory first, then classpath root
        return Paths.get(System.getProperty("user.dir"), pathStr);
    }

    // ── Parser: tables.md ─────────────────────────────────────────────────────

    private void loadTablesMd(Path path) {
        try {
            String text = Files.readString(path);
            String currentSchema = "dbo";
            String lastTable = null;

            // Pattern: - `[schema].[table]` optionally 🔑
            Pattern tablePattern = Pattern.compile("^-\\s+`(\\[.+?\\]\\.\\[.+?\\])`(.*)$");
            // Pattern: Schema section header
            Pattern schemaPattern = Pattern.compile("^##\\s+Schema:\\s+(\\w+)");
            // Pattern: column line
            Pattern colPattern = Pattern.compile("^\\s+-\\s+Columns:\\s+(.+)");

            for (String line : text.split("\n")) {
                Matcher sm = schemaPattern.matcher(line);
                if (sm.find()) {
                    currentSchema = sm.group(1);
                    continue;
                }

                Matcher tm = tablePattern.matcher(line);
                if (tm.find()) {
                    lastTable = tm.group(1);
                    tableList.add(lastTable);
                    if (line.contains("🔑")) {
                        workshopTables.add(lastTable);
                    }
                    if ("catalog".equalsIgnoreCase(currentSchema)) {
                        catalogTables.add(lastTable);
                    }
                    continue;
                }

                Matcher cm = colPattern.matcher(line);
                if (cm.find() && lastTable != null) {
                    String colsStr = cm.group(1).trim();
                    tableSchema.put(lastTable, "Table " + lastTable + ": " + colsStr);
                }
            }

            log.info("[SchemaLoader] tables.md → {} tables, {} with WorkshopId, {} Catalog tables",
                tableList.size(), workshopTables.size(), catalogTables.size());

        } catch (IOException e) {
            throw new RuntimeException("Failed to read tables.md: " + e.getMessage(), e);
        }
    }

    // ── Parser: scripts.md ────────────────────────────────────────────────────

    private void loadScriptsMdSchema(Path path) {
        try {
            String text = Files.readString(path);

            // Match: CREATE TABLE [schema].[table] ( ... )
            Pattern tablePattern = Pattern.compile(
                "CREATE\\s+TABLE\\s+\\[(.+?)\\]\\.\\[(.+?)\\]\\s*\\((.*?)\\n\\)",
                Pattern.CASE_INSENSITIVE | Pattern.DOTALL);

            // Match column lines: [colName] [dataType]
            Pattern colPattern = Pattern.compile(
                "^\\s+\\[(\\w+)\\]\\s+\\[(\\w+)\\]",
                Pattern.MULTILINE);

            Set<String> skip = new HashSet<>(Arrays.asList(
                "CONSTRAINT", "PRIMARY", "UNIQUE", "FOREIGN", "INDEX", "CHECK", "KEY"));

            int updated = 0;
            Matcher tm = tablePattern.matcher(text);
            while (tm.find()) {
                String schema = tm.group(1);
                String table = tm.group(2);
                String colBlock = tm.group(3);
                String fullName = "[" + schema + "].[" + table + "]";

                List<String> cols = new ArrayList<>();
                Matcher cm = colPattern.matcher(colBlock);
                while (cm.find()) {
                    String colName = cm.group(1);
                    String colType = cm.group(2);
                    if (skip.contains(colName.toUpperCase())) continue;
                    cols.add(colName + " (" + colType + ")");
                }

                if (!cols.isEmpty()) {
                    tableSchema.put(fullName,
                        "Table " + fullName + ":\n  " + String.join("\n  ", cols));
                    updated++;
                }
            }

            log.info("[SchemaLoader] scripts.md → enriched schema for {} tables", updated);

        } catch (IOException e) {
            log.warn("[SchemaLoader] Could not read scripts.md: {}", e.getMessage());
        }
    }

    // ── Parser: relationships.md ──────────────────────────────────────────────

    private void loadRelationshipsMd(Path path) {
        try {
            String text = Files.readString(path);

            // Match: ### Pattern A: description \n```sql\n...\n```
            Pattern patternBlock = Pattern.compile(
                "###\\s+Pattern\\s+(\\w):\\s+(.+?)\\n```sql\\n(.+?)```",
                Pattern.DOTALL);

            Matcher m = patternBlock.matcher(text);
            while (m.find()) {
                String letter = m.group(1);
                String description = m.group(2).trim();
                String sqlSnippet = m.group(3).trim();
                bridgePatterns.put(letter, sqlSnippet);
                log.debug("[SchemaLoader] Bridge pattern {}: {}", letter, description);
            }

            log.info("[SchemaLoader] relationships.md → {} bridge patterns loaded",
                bridgePatterns.size());

        } catch (IOException e) {
            log.warn("[SchemaLoader] Could not read relationships.md: {}", e.getMessage());
        }
    }

    // ── Public Accessors ──────────────────────────────────────────────────────

    public List<String> getTableList() {
        ensureLoaded();
        return Collections.unmodifiableList(tableList);
    }

    public String getSchemaForTables(List<String> tableNames) {
        ensureLoaded();
        List<String> lines = new ArrayList<>();
        for (String t : tableNames) {
            String schema = tableSchema.get(t);
            lines.add(schema != null ? schema : "Table " + t + ": (schema not available)");
        }
        return String.join("\n\n", lines);
    }

    public List<String> checkWorkshopColumn(List<String> tableNames) {
        ensureLoaded();
        List<String> result = new ArrayList<>();
        for (String t : tableNames) {
            if (workshopTables.contains(t)) result.add(t);
        }
        log.debug("[SchemaLoader] WorkshopId direct check: {}", result);
        return result;
    }

    public boolean isCatalogTable(String fullName) {
        ensureLoaded();
        return catalogTables.contains(fullName);
    }

    public boolean isReferenceTable(String fullName) {
        ensureLoaded();
        boolean result = catalogTables.contains(fullName);
        log.debug("[SchemaLoader] isReferenceTable({}) → {}", fullName, result);
        return result;
    }

    public List<String> getWorkshopTablesList() {
        ensureLoaded();
        List<String> list = new ArrayList<>(workshopTables);
        Collections.sort(list);
        return list;
    }

    public String getBridgePattern(String letter) {
        ensureLoaded();
        return bridgePatterns.getOrDefault(letter, "");
    }

    public List<String> getAllColumnNames(String fullName) {
        ensureLoaded();
        String schemaStr = tableSchema.getOrDefault(fullName, "");
        List<String> cols = new ArrayList<>();
        Matcher m = Pattern.compile("(\\w+)\\s+\\(\\w+\\)").matcher(schemaStr);
        while (m.find()) cols.add(m.group(1));
        return cols;
    }

    public boolean tableExists(String fullName) {
        ensureLoaded();
        return tableSchema.containsKey(fullName);
    }

    public SchemaStats getStats() {
        ensureLoaded();
        return SchemaStats.builder()
            .totalTables(tableList.size())
            .workshopTables(workshopTables.size())
            .catalogTables(catalogTables.size())
            .bridgePatterns(bridgePatterns.size())
            .tablesFile(tablesMdPath)
            .relationshipsFile(relationshipsMdPath)
            .build();
    }

    public String getTablesMarkdownContent() {
        try {
            return Files.readString(resolveFile(tablesMdPath));
        } catch (IOException e) {
            return "";
        }
    }

    public String getRelationshipsMarkdownContent() {
        try {
            return Files.readString(resolveFile(relationshipsMdPath));
        } catch (IOException e) {
            return "";
        }
    }

    private void ensureLoaded() {
        if (!loaded.get()) loadSchema();
    }
}
