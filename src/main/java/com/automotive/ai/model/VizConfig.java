package com.automotive.ai.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class VizConfig {
    @JsonProperty("chart_type")
    private String chartType;
    @JsonProperty("x_column")
    private String xColumn;
    @JsonProperty("y_column")
    private String yColumn;
    @JsonProperty("color_column")
    private String colorColumn;
    private String title;
}
