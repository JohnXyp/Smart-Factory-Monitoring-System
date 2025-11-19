package main.java.com.sfms.domain;

import java.time.LocalDateTime;

public class EnergyConsumptionRecord {

    private int id;
    private int machineId;
    private LocalDateTime periodStartRaw;
    private LocalDateTime periodEndRaw;
    private double kwh;
    private Double cost;  // μπορεί να είναι null

    public EnergyConsumptionRecord(int id,
                                    int machineId,
                                    LocalDateTime periodStartRaw,
                                    LocalDateTime periodEndRaw,
                                    double kwh,
                                    Double cost) {
        this.id = id;
        this.machineId = machineId;
        this.periodStartRaw = periodStartRaw;
        this.periodEndRaw = periodEndRaw;
        this.kwh = kwh;
        this.cost = cost;
    }

    public int getId() {
        return id;
    }

    public int getMachineId() {
        return machineId;
    }

    public String getPeriodStart() {
        return periodStartRaw != null ? periodStartRaw.toString() : "";
    }

    public String getPeriodEnd() {
        return periodEndRaw != null ? periodEndRaw.toString() : "";
    }

    public double getKwh() {
        return kwh;
    }

    public Double getCost() {
        return cost;
    }

    public LocalDateTime getPeriodStartRaw() {
        return periodStartRaw;
    }

    public LocalDateTime getPeriodEndRaw() {
        return periodEndRaw;
    }
}