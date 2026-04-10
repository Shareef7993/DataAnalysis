package com.automotive.ai.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class WorkshopMode {
    private String mode;
    @JsonProperty("tables_with_workshop")
    private List<String> tablesWithWorkshop;
    @JsonProperty("mapped_tables")
    private List<String> mappedTables;
}
