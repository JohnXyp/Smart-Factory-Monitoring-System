package main.java.com.sfms.service;

import main.java.com.sfms.config.DatabaseConfig;
import main.java.com.sfms.domain.AlertLog;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class AlertService {

    public List<AlertLog> getAllAlerts() throws SQLException {
        String sql =
                "SELECT alert_id, source, ref_id, level, message, created_at " +
                "FROM smart_factory.alert_log " +
                "ORDER BY created_at DESC";

        return queryAlerts(sql, null, null);
    }

    public List<AlertLog> getAlerts(String source, Integer refIdFilter) throws SQLException {
        StringBuilder sb = new StringBuilder(
                "SELECT alert_id, source, ref_id, level, message, created_at " +
                "FROM smart_factory.alert_log "
        );

        List<Object> params = new ArrayList<>();
        boolean whereAdded = false;

        if (source != null) {
            sb.append("WHERE source = ? ");
            params.add(source);
            whereAdded = true;
        }

        if (refIdFilter != null) {
            sb.append(whereAdded ? "AND " : "WHERE ");
            sb.append("ref_id = ? ");
            params.add(refIdFilter);
        }

        sb.append("ORDER BY created_at DESC");

        return queryAlerts(sb.toString(), params.toArray(), null);
    }

    // ----------------- private helpers -----------------

    private List<AlertLog> queryAlerts(String sql, Object[] params, Integer limit) throws SQLException {
        List<AlertLog> result = new ArrayList<>();

        try (Connection conn = DatabaseConfig.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            if (params != null) {
                for (int i = 0; i < params.length; i++) {
                    ps.setObject(i + 1, params[i]);
                }
            }

            try (ResultSet rs = ps.executeQuery()) {
                int count = 0;
                while (rs.next()) {
                    int id = rs.getInt("alert_id");
                    String source = rs.getString("source");
                    Integer refId = rs.getObject("ref_id") != null ? rs.getInt("ref_id") : null;
                    String level = rs.getString("level");
                    String message = rs.getString("message");

                    Timestamp ts = rs.getTimestamp("created_at");
                    LocalDateTime createdAt = ts != null ? ts.toLocalDateTime() : null;

                    AlertLog alert = new AlertLog(
                            id,
                            source,
                            refId,
                            level,
                            message,
                            createdAt
                    );
                    result.add(alert);

                    if (limit != null) {
                        count++;
                        if (count >= limit) break;
                    }
                }
            }
        }

        return result;
    }
}