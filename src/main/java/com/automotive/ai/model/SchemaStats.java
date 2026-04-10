package com.automotive.ai.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SchemaStats {
    private int totalTables;
    private int workshopTables;
    private int catalogTables;
    private int bridgePatterns;
    private String tablesFile;
    private String relationshipsFile;
}