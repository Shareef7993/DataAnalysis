package com.automotive.ai.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class QueryResult {
	private List<String> columns;
	private List<List<Object>> rows;
	private String sql;
	private String message;
}