package com.automotive.ai.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class HealthResponse {
    private String status;
    @JsonProperty("schema_source")
    private String schemaSource;
    @JsonProperty("total_tables")
    private int totalTables;
    @JsonProperty("workshop_tables")
    private int workshopTables;
    @JsonProperty("catalog_tables")
    private int catalogTables;
    @JsonProperty("bridge_patterns")
    private int bridgePatterns;
    @JsonProperty("db_hits_per_query")
    private int dbHitsPerQuery;
}
