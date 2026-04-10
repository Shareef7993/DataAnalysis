package com.automotive.ai.service;

import com.automotive.ai.model.VizConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.*;

@Slf4j
@Service
public class VisualizerService {

    public Map<String, Object> autoVisualize(List<String> columns,
                                              List<List<Object>> rows,
                                              VizConfig vizConfig) {
        if (vizConfig == null || "table".equals(vizConfig.getChartType())
                || columns == null || rows == null || rows.isEmpty()) {
            return buildTableFallback(columns, rows, vizConfig);
        }

        String xCol = vizConfig.getXColumn();
        String yCol = vizConfig.getYColumn();

        if (xCol == null || yCol == null
                || !columns.contains(xCol) || !columns.contains(yCol)) {
            log.warn("[Viz] x/y column not found — falling back to table");
            return buildTableFallback(columns, rows, vizConfig);
        }

        int xIdx = columns.indexOf(xCol);
        int yIdx = columns.indexOf(yCol);

        List<Object> xValues = new ArrayList<>();
        List<Object> yValues = new ArrayList<>();
        for (List<Object> row : rows) {
            xValues.add(row.get(xIdx));
            yValues.add(row.get(yIdx));
        }

        Map<String, Object> chart = new LinkedHashMap<>();
        chart.put("chart_type", vizConfig.getChartType());
        chart.put("title", vizConfig.getTitle() != null ? vizConfig.getTitle() : "Query Results");
        chart.put("x_column", xCol);
        chart.put("y_column", yCol);
        chart.put("color_column", vizConfig.getColorColumn());
        chart.put("x_values", xValues);
        chart.put("y_values", yValues);
        chart.put("_rendered_as", vizConfig.getChartType());

        log.debug("[Viz] Built {} chart: {} x {} ({} points)",
            vizConfig.getChartType(), xCol, yCol, xValues.size());
        return chart;
    }

    private Map<String, Object> buildTableFallback(List<String> columns,
                                                    List<List<Object>> rows,
                                                    VizConfig vizConfig) {
        Map<String, Object> chart = new LinkedHashMap<>();
        chart.put("chart_type", "table");
        chart.put("title", vizConfig != null && vizConfig.getTitle() != null
            ? vizConfig.getTitle() : "Query Results");
        chart.put("columns", columns);
        chart.put("rows", rows);
        chart.put("_rendered_as", "table");
        return chart;
    }
}