package main.java.com.sfms.service;

import main.java.com.sfms.config.DatabaseConfig;
import main.java.com.sfms.domain.EnergyRecord;
import main.java.com.sfms.domain.EnergyConsumptionRecord;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import java.sql.*;

public class EnergyService {

    private static final String PROC_ENERGY_INSERT_KEY = "proc.energy.insert";

    public int createEnergyRecord(EnergyRecord e) throws SQLException {
        String procName = DatabaseConfig.getProcName(PROC_ENERGY_INSERT_KEY);
        String sql = "SELECT " + procName + "(?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConfig.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, e.getMachineId());

            if (e.getPeriodStart() != null) {
                ps.setTimestamp(2, Timestamp.valueOf(e.getPeriodStart()));
            } else {
                ps.setNull(2, Types.TIMESTAMP);
            }

            if (e.getPeriodEnd() != null) {
                ps.setTimestamp(3, Timestamp.valueOf(e.getPeriodEnd()));
            } else {
                ps.setNull(3, Types.TIMESTAMP);
            }

            ps.setDouble(4, e.getKwh());
            ps.setDouble(5, e.getCost());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    e.setId(id);
                    return id;
                } else {
                    throw new SQLException("sp_energy_consumption_insert did not return id");
                }
            }
        }
    }
    public List<EnergyConsumptionRecord> getAllEnergyRecords() throws SQLException {
        String sql =
                "SELECT energy_id, machine_id, period_start, period_end, kwh, cost " +
                "FROM smart_factory.energy_consumption " +
                "ORDER BY period_start DESC";

        List<EnergyConsumptionRecord> result = new ArrayList<>();

        try (Connection conn = DatabaseConfig.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("energy_id");
                int machineId = rs.getInt("machine_id");

                Timestamp tsStart = rs.getTimestamp("period_start");
                Timestamp tsEnd = rs.getTimestamp("period_end");

                LocalDateTime start = tsStart != null ? tsStart.toLocalDateTime() : null;
                LocalDateTime end = tsEnd != null ? tsEnd.toLocalDateTime() : null;

                double kwh = rs.getDouble("kwh");
                Double cost = rs.getObject("cost") != null ? rs.getDouble("cost") : null;

                EnergyConsumptionRecord rec = new EnergyConsumptionRecord(
                        id,
                        machineId,
                        start,
                        end,
                        kwh,
                        cost
                );
                result.add(rec);
            }
        }

        return result;
    }
}