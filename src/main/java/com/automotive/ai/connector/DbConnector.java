package com.automotive.ai.connector;

import com.automotive.ai.model.QueryResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/**
 * DbConnector — Java port of db_connector.py
 *
 * ONLY component that hits the database.
 * Automatically injects TOP N if not already present.
 */
@Slf4j
@Component
public class DbConnector {

    private final JdbcTemplate jdbcTemplate;

    @Value("${query.max.rows:500}")
    private int maxRows;

    private static final Pattern TOP_PATTERN =
        Pattern.compile("\\bTOP\\s+\\d+\\b", Pattern.CASE_INSENSITIVE);

    private static final Pattern SELECT_DISTINCT_PATTERN =
        Pattern.compile("^(SELECT\\s+)(DISTINCT\\s+)?",
            Pattern.CASE_INSENSITIVE | Pattern.DOTALL);

    public DbConnector(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    /**
     * Execute a T-SQL query and return columns + rows.
     * Automatically injects TOP {maxRows} if not already present.
     */
    public QueryResult runQuery(String sql) {
        String finalSql = injectTopN(sql.trim());
        log.debug("[DbConnector] Executing SQL:\n{}", finalSql);

        try {
            final String[] columns = new String[0];
            final List<String> columnHolder = new ArrayList<>();
            final List<List<Object>> rows = new ArrayList<>();

            jdbcTemplate.query(finalSql, rs -> {
                // Capture column metadata on first row setup
                if (columnHolder.isEmpty()) {
                    int colCount = rs.getMetaData().getColumnCount();
                    for (int i = 1; i <= colCount; i++) {
                        columnHolder.add(rs.getMetaData().getColumnLabel(i));
                    }
                }
                List<Object> row = new ArrayList<>();
                for (int i = 1; i <= columnHolder.size(); i++) {
                    row.add(rs.getObject(i));
                }
                rows.add(row);
            });

            // Handle case where 0 rows returned (columns still needed)
            if (columnHolder.isEmpty()) {
                // Re-run with PreparedStatement to get metadata even with 0 rows
                jdbcTemplate.query(connection -> {
                    var ps = connection.prepareStatement(finalSql);
                    ps.setMaxRows(1);
                    return ps;
                }, rs -> {
                    if (columnHolder.isEmpty()) {
                        int colCount = rs.getMetaData().getColumnCount();
                        for (int i = 1; i <= colCount; i++) {
                            columnHolder.add(rs.getMetaData().getColumnLabel(i));
                        }
                    }
                });
            }

            log.info("[DbConnector] Returned {} rows × {} columns",
                rows.size(), columnHolder.size());

            return QueryResult.builder()
                .columns(columnHolder)
                .rows(rows)
                .sql(finalSql)
                .build();

        } catch (Exception e) {
            throw new RuntimeException(
                "Query failed: " + e.getMessage() + "\nSQL: " + finalSql, e);
        }
    }

    /**
     * Inject TOP N after SELECT [DISTINCT] if not already present.
     * Mirrors Python: re.sub(r'^(SELECT\s+)(DISTINCT\s+)?', ...)
     */
    private String injectTopN(String sql) {
        if (TOP_PATTERN.matcher(sql).find()) {
            return sql; // already has TOP N
        }

        java.util.regex.Matcher m = SELECT_DISTINCT_PATTERN.matcher(sql);
        if (m.find()) {
            String select = m.group(1);           // "SELECT "
            String distinct = m.group(2) != null ? m.group(2) : ""; // "DISTINCT " or ""
            String replacement = select + distinct + "TOP " + maxRows + " ";
            return m.replaceFirst(java.util.regex.Matcher.quoteReplacement(replacement));
        }

        return sql;
    }
}
