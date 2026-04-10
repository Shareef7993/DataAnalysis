package com.automotive.ai.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class ColumnAnalysis {

    private final List<String> numericCols;
    private final List<String> textCols;
    private final List<String> idCols;
    private final boolean usable;

}