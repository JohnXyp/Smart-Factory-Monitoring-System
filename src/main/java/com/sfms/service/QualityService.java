package main.java.com.sfms.service;

import main.java.com.sfms.config.DatabaseConfig;
import main.java.com.sfms.domain.QualityInspection;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class QualityService {

    public List<QualityInspection> getAllInspections() throws SQLException {
        String sql =
                "SELECT inspection_id, batch_code, line, inspected_at, " +
                "       accepted, rejected, inspector, remarks " +
                "FROM smart_factory.quality_inspection " +
                "ORDER BY inspected_at DESC";

        List<QualityInspection> result = new ArrayList<>();

        try (Connection conn = DatabaseConfig.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("inspection_id");
                String batchCode = rs.getString("batch_code");
                String line = rs.getString("line");

                Timestamp ts = rs.getTimestamp("inspected_at");
                LocalDateTime inspectedAt = ts != null ? ts.toLocalDateTime() : null;

                int accepted = rs.getInt("accepted");
                int rejected = rs.getInt("rejected");
                String inspector = rs.getString("inspector");
                String remarks = rs.getString("remarks");

                QualityInspection qi = new QualityInspection(
                        id,
                        batchCode,
                        line,
                        inspectedAt,
                        accepted,
                        rejected,
                        inspector,
                        remarks
                );
                result.add(qi);
            }
        }

        return result;
    }
}