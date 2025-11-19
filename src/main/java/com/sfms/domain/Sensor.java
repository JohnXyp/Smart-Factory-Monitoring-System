package main.java.com.sfms.domain;

public class Sensor {

    private int id;
    private int machineId;
    private String type;      // temp, vibration, power, ...
    private String unit;      // °C, m/s^2, kW, ...
    private Double minThreshold;
    private Double maxThreshold;
    private boolean active;
    private String description;

    public Sensor(int id, int machineId, String type, String unit,
                    Double minThreshold, Double maxThreshold,
                    boolean active, String description) {
        this.id = id;
        this.machineId = machineId;
        this.type = type;
        this.unit = unit;
        this.minThreshold = minThreshold;
        this.maxThreshold = maxThreshold;
        this.active = active;
        this.description = description;
    }

    // Constructor για νέο sensor (χωρίς id)
    public Sensor(int machineId, String type, String unit,
                    Double minThreshold, Double maxThreshold,
                    boolean active, String description) {
        this(0, machineId, type, unit, minThreshold, maxThreshold, active, description);
    }

    public int getId() { return id; }
    public int getMachineId() { return machineId; }
    public String getType() { return type; }
    public String getUnit() { return unit; }
    public Double getMinThreshold() { return minThreshold; }
    public Double getMaxThreshold() { return maxThreshold; }
    public boolean isActive() { return active; }
    public String getDescription() { return description; }

    public void setId(int id) { this.id = id; }

    @Override
    public String toString() {
        return "Sensor{" +
                "id=" + id +
                ", machineId=" + machineId +
                ", type='" + type + '\'' +
                ", unit='" + unit + '\'' +
                ", minThreshold=" + minThreshold +
                ", maxThreshold=" + maxThreshold +
                ", active=" + active +
                ", description='" + description + '\'' +
                '}';
    }
}