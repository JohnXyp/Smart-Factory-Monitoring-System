package main.java.com.sfms;

import main.java.com.sfms.domain.EnergyRecord;
import main.java.com.sfms.service.EnergyService;

import java.time.LocalDateTime;

public class TestEnergy {

    public static void main(String[] args) {
        EnergyService service = new EnergyService();

        try {
            LocalDateTime start = LocalDateTime.now().minusHours(1);
            LocalDateTime end   = LocalDateTime.now();

            EnergyRecord er = new EnergyRecord(
                    1,          // machine_id
                    start,
                    end,
                    12.5,       // kWh σε αυτό το διάστημα
                    3.40        // κόστος ευρώ
            );

            int id = service.createEnergyRecord(er);
            System.out.println("Created energy record with id = " + id);
            System.out.println(er);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}