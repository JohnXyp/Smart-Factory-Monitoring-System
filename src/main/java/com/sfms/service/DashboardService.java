package main.java.com.sfms.service;

import main.java.com.sfms.config.DatabaseConfig;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DashboardService {

    public int getTotalMachines() throws SQLException {
        String sql = "SELECT COUNT(*) FROM smart_factory.machine";
        try (Connection conn = DatabaseConfig.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            rs.next();
            return rs.getInt(1);
        }
    }

    public int getActiveSensors() throws SQLException {
        String sql = "SELECT COUNT(*) FROM smart_factory.sensor WHERE is_active = TRUE";
        try (Connection conn = DatabaseConfig.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            rs.next();
            return rs.getInt(1);
        }
    }

    public int getCriticalAlertsLast24h() throws SQLException {
        String sql = "SELECT COUNT(*) FROM smart_factory.alert_log " +
                        "WHERE level = 'critical' " +
                        "AND created_at >= NOW() - INTERVAL '24 hours'";
        try (Connection conn = DatabaseConfig.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            rs.next();
            return rs.getInt(1);
        }
    }

    public double getEnergyLast24h() throws SQLException {
        String sql = "SELECT COALESCE(SUM(kwh), 0) " +
                        "FROM smart_factory.energy_consumption " +
                        "WHERE period_end >= NOW() - INTERVAL '24 hours'";
        try (Connection conn = DatabaseConfig.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            rs.next();
            return rs.getDouble(1);
        }
    }
}