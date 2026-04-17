package com.automotive.ai.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class AskResponse {
    private boolean success;
    private String question;
    @JsonProperty("relevant_tables")
    private List<String> relevantTables;
    @JsonProperty("workshop_mode")
    private String workshopMode;
    private String sql;
    private List<String> columns;
    private List<List<Object>> rows;
    @JsonProperty("viz_config")
    private VizConfig vizConfig;
    private Object chart;
    private String error;
    private String message;
}