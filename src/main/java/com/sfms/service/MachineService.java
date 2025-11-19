package main.java.com.sfms.service;

import main.java.com.sfms.config.DatabaseConfig;
import main.java.com.sfms.domain.Machine;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class MachineService {

    private static final String PROC_MACHINE_LIST_KEY   = "proc.machine.list";
    private static final String PROC_MACHINE_INSERT_KEY = "proc.machine.insert";
    private static final String PROC_MACHINE_UPDATE_KEY = "proc.machine.update";
    private static final String PROC_MACHINE_DELETE_KEY = "proc.machine.delete";

    // Λίστα όλων των μηχανών (sp_machine_list)
    public List<Machine> getAllMachines() throws SQLException {
        List<Machine> machines = new ArrayList<>();

        String procName = DatabaseConfig.getProcName(PROC_MACHINE_LIST_KEY);
        String sql = "SELECT * FROM " + procName + "()";

        try (Connection conn = DatabaseConfig.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    int id = rs.getInt("machine_id");
                    String code = rs.getString("code");
                    String name = rs.getString("name");
                    String line = rs.getString("line");
                    String status = rs.getString("status");
                    Date installedDate = rs.getDate("installed_at");
                    LocalDate installedAt = installedDate != null ? installedDate.toLocalDate() : null;
                    String manufacturer = rs.getString("manufacturer");
                    String model = rs.getString("model");

                    Machine m = new Machine(id, code, name, line, status, installedAt, manufacturer, model);
                    machines.add(m);
                }
        }

        return machines;
    }

    // Δημιουργία νέας μηχανής (sp_machine_insert)
    public int createMachine(Machine m) throws SQLException {
        String procName = DatabaseConfig.getProcName(PROC_MACHINE_INSERT_KEY);
        String sql = "SELECT " + procName + "(?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConfig.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, m.getCode());
            ps.setString(2, m.getName());
            ps.setString(3, m.getLine());
            ps.setString(4, m.getStatus());
            ps.setDate(5, m.getInstalledAt() != null ? Date.valueOf(m.getInstalledAt()) : null);
            ps.setString(6, m.getManufacturer());
            ps.setString(7, m.getModel());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int newId = rs.getInt(1);
                    m.setId(newId);
                    return newId;
                } else {
                    throw new SQLException("sp_machine_insert did not return an id");
                }
            }
        }
    }

    // Ενημέρωση υπάρχουσας μηχανής (sp_machine_update)
    public void updateMachine(Machine m) throws SQLException {
        if (m.getId() == 0) {
            throw new IllegalArgumentException("Machine id must be set for update");
        }

        String procName = DatabaseConfig.getProcName(PROC_MACHINE_UPDATE_KEY);
        String sql = "SELECT " + procName + "(?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConfig.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, m.getId());
            ps.setString(2, m.getCode());
            ps.setString(3, m.getName());
            ps.setString(4, m.getLine());
            ps.setString(5, m.getStatus());
            ps.setDate(6, m.getInstalledAt() != null ? Date.valueOf(m.getInstalledAt()) : null);
            ps.setString(7, m.getManufacturer());
            ps.setString(8, m.getModel());

            ps.executeQuery(); // η sp_machine_update είναι VOID, αλλά SELECT ...() χρειάζεται executeQuery
        }
    }

    // Διαγραφή μηχανής (sp_machine_delete)
    public void deleteMachine(int id) throws SQLException {
        String procName = DatabaseConfig.getProcName(PROC_MACHINE_DELETE_KEY);
        String sql = "SELECT " + procName + "(?)";

        try (Connection conn = DatabaseConfig.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeQuery();
        }
    }
}