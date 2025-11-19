package main.java.com.sfms.domain;

import java.time.LocalDateTime;

public class EnergyRecord {

    private int id;
    private int machineId;
    private LocalDateTime periodStart;
    private LocalDateTime periodEnd;
    private double kwh;
    private double cost;

    public EnergyRecord(int id,
                        int machineId,
                        LocalDateTime periodStart,
                        LocalDateTime periodEnd,
                        double kwh,
                        double cost) {
        this.id = id;
        this.machineId = machineId;
        this.periodStart = periodStart;
        this.periodEnd = periodEnd;
        this.kwh = kwh;
        this.cost = cost;
    }

    public EnergyRecord(int machineId,
                        LocalDateTime periodStart,
                        LocalDateTime periodEnd,
                        double kwh,
                        double cost) {
        this(0, machineId, periodStart, periodEnd, kwh, cost);
    }

    public int getId() { return id; }
    public int getMachineId() { return machineId; }
    public LocalDateTime getPeriodStart() { return periodStart; }
    public LocalDateTime getPeriodEnd() { return periodEnd; }
    public double getKwh() { return kwh; }
    public double getCost() { return cost; }

    public void setId(int id) { this.id = id; }

    @Override
    public String toString() {
        return "EnergyRecord{" +
                "id=" + id +
                ", machineId=" + machineId +
                ", periodStart=" + periodStart +
                ", periodEnd=" + periodEnd +
                ", kwh=" + kwh +
                ", cost=" + cost +
                '}';
    }
}