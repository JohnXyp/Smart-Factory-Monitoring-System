package main.java.com.sfms;

import main.java.com.sfms.domain.Sensor;
import main.java.com.sfms.domain.AlertLog;
import main.java.com.sfms.service.SensorService;
import main.java.com.sfms.service.ReadingService;
import main.java.com.sfms.service.AlertService;

import java.time.LocalDateTime;
import java.util.List;

public class TestSensors {

    public static void main(String[] args) {
        SensorService sensorService = new SensorService();
        ReadingService readingService = new ReadingService();
        AlertService alertService = new AlertService();

        try {
            Sensor s = new Sensor(
                    1,          // machineId
                    "temp",     // type
                    "°C",       // unit
                    10.0,       // min threshold
                    80.0,       // max threshold
                    true,
                    "Test temperature sensor"
            );

            int sensorId = sensorService.createSensor(s);
            System.out.println("Created sensor with id = " + sensorId);

            readingService.createReading(sensorId, LocalDateTime.now(), 50.0);
            System.out.println("Inserted normal reading (50.0)");

            readingService.createReading(sensorId, LocalDateTime.now().plusSeconds(5), 120.0);
            System.out.println("Inserted bad reading (120.0)");

            List<AlertLog> alerts = alertService.getAlerts("sensor", null);
            System.out.println("\nAlerts from DB (source = sensor):");
            for (AlertLog a : alerts) {
                System.out.println(a);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}