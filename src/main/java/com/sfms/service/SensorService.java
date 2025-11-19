package main.java.com.sfms.service;

import main.java.com.sfms.config.DatabaseConfig;
import main.java.com.sfms.domain.Sensor;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SensorService {

    private static final String PROC_SENSOR_INSERT_KEY = "proc.sensor.insert";

    public int createSensor(Sensor sensor) throws SQLException {
        String procName = DatabaseConfig.getProcName(PROC_SENSOR_INSERT_KEY);
        String sql = "SELECT " + procName + "(?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConfig.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, sensor.getMachineId());
            ps.setString(2, sensor.getType());
            ps.setString(3, sensor.getUnit());

            if (sensor.getMinThreshold() != null) {
                ps.setDouble(4, sensor.getMinThreshold());
            } else {
                ps.setNull(4, Types.DOUBLE);
            }

            if (sensor.getMaxThreshold() != null) {
                ps.setDouble(5, sensor.getMaxThreshold());
            } else {
                ps.setNull(5, Types.DOUBLE);
            }

            ps.setBoolean(6, sensor.isActive());

            ps.setString(7, sensor.getDescription());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    sensor.setId(id);
                    return id;
                } else {
                    throw new SQLException("sp_sensor_insert did not return id");
                }
            }
        }
    }

    public List<Sensor> getAllSensors() throws SQLException {
        String sql =
                "SELECT sensor_id, machine_id, type, unit, " +
                "       min_threshold, max_threshold, is_active, description " +
                "FROM smart_factory.sensor " +
                "ORDER BY sensor_id";

        List<Sensor> result = new ArrayList<>();

        try (Connection conn = DatabaseConfig.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Sensor s = new Sensor(
                        rs.getInt("sensor_id"),
                        rs.getInt("machine_id"),
                        rs.getString("type"),
                        rs.getString("unit"),
                        rs.getObject("min_threshold") != null ? rs.getDouble("min_threshold") : null,
                        rs.getObject("max_threshold") != null ? rs.getDouble("max_threshold") : null,
                        rs.getBoolean("is_active"),
                        rs.getString("description")
                );
                s.setId(rs.getInt("sensor_id"));
                result.add(s);
            }
        }

        return result;
    }
}