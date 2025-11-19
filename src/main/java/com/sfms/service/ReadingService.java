package main.java.com.sfms.service;

import main.java.com.sfms.config.DatabaseConfig;

import java.sql.*;
import java.time.LocalDateTime;

public class ReadingService {

    private static final String PROC_READING_INSERT_KEY = "proc.reading.insert";

    public long createReading(int sensorId, LocalDateTime timestamp, double value) throws SQLException {
        String procName = DatabaseConfig.getProcName(PROC_READING_INSERT_KEY);
        String sql = "SELECT " + procName + "(?, ?, ?)";

        try (Connection conn = DatabaseConfig.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, sensorId);
            ps.setTimestamp(2, Timestamp.valueOf(timestamp));
            ps.setDouble(3, value);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong(1); // reading_id
                } else {
                    throw new SQLException("sp_sensor_reading_insert did not return id");
                }
            }
        }
    }
}