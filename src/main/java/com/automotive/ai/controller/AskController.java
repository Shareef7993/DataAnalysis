package com.automotive.ai.controller;

import com.automotive.ai.loader.SchemaLoader;
import com.automotive.ai.model.*;
import com.automotive.ai.service.GeminiAgentService;
import com.automotive.ai.service.VisualizerService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * AskController — Java port of app.py (Flask routes)
 *
 * GET  /          → health check (schema stats)
 * POST /ask       → full AI pipeline: question → SQL → results → chart
 */
@Slf4j
@RestController
@CrossOrigin(origins = "*", allowedHeaders = "*", methods = {RequestMethod.GET, RequestMethod.POST})
public class AskController {

    private final GeminiAgentService geminiAgentService;
    private final VisualizerService  visualizerService;
    private final SchemaLoader       schemaLoader;

    public AskController(GeminiAgentService geminiAgentService,
                         VisualizerService visualizerService,
                         SchemaLoader schemaLoader) {
        this.geminiAgentService = geminiAgentService;
        this.visualizerService  = visualizerService;
        this.schemaLoader       = schemaLoader;
    }

    // ── GET / — Health check ──────────────────────────────────────────────────

    @GetMapping("/")
    public ResponseEntity<HealthResponse> health() {
        SchemaStats stats = schemaLoader.getStats();
        return ResponseEntity.ok(
            HealthResponse.builder()
                .status("Backend is running")
                .schemaSource("tables.md + relationships.md + scripts.md (in-memory)")
                .totalTables(stats.getTotalTables())
                .workshopTables(stats.getWorkshopTables())
                .catalogTables(stats.getCatalogTables())
                .bridgePatterns(stats.getBridgePatterns())
                .dbHitsPerQuery(1)
                .build()
        );
    }

    // ── POST /ask — Main pipeline ─────────────────────────────────────────────

    @PostMapping("/ask")
    public ResponseEntity<?> askQuestion(@RequestBody AskRequest request) {

        if (request == null || request.getQuestion() == null) {
            return ResponseEntity.badRequest()
                .body(Map.of("error", "Missing 'question' in request body"));
        }

        String question = request.getQuestion().strip();
        if (question.isEmpty()) {
            return ResponseEntity.badRequest()
                .body(Map.of("error", "Question cannot be empty"));
        }

        // Run full AI pipeline
        AskResponse result = geminiAgentService.ask(question);

        if (!result.isSuccess()) {
            return ResponseEntity.internalServerError()
                .body(Map.of(
                    "success", false,
                    "error",   result.getError() != null ? result.getError() : "Unknown error",
                    "sql",     result.getSql() != null ? result.getSql() : ""
                ));
        }

        // Build chart
        Map<String, Object> chartJson = visualizerService.autoVisualize(
            result.getColumns(),
            result.getRows(),
            result.getVizConfig()
        );

        // If Visualizer fell back to table, update viz_config to match
        VizConfig vizConfig = result.getVizConfig();
        if (chartJson != null) {
            String renderedAs = (String) chartJson.get("_rendered_as");
            if ("table".equals(renderedAs)) {
                vizConfig = VizConfig.builder()
                    .chartType("table")
                    .xColumn(null)
                    .yColumn(null)
                    .colorColumn(null)
                    .title(vizConfig.getTitle())
                    .build();
            }
        }

        return ResponseEntity.ok(
        	    AskResponse.builder()
        	        .success(true)
        	        .question(result.getQuestion())
        	        .workshopMode(result.getWorkshopMode())
        	        .sql(result.getSql())
        	        .columns(result.getColumns())
        	        .rows(result.getRows())
        	        .vizConfig(vizConfig)
        	        .chart(chartJson)
        	        .relevantTables(result.getRelevantTables())
        	        .message(result.getMessage())   // ← ADD THIS LINE
        	        .build()
        	);
    }
}