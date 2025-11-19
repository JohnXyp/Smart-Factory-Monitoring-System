package main.java.com.sfms.domain;

import java.time.LocalDate;

public class Machine {

    private int id;
    private String code;
    private String name;
    private String line;
    private String status;
    private LocalDate installedAt;
    private String manufacturer;
    private String model;

    public Machine(int id, String code, String name, String line,
                    String status, LocalDate installedAt,
                    String manufacturer, String model) {
        this.id = id;
        this.code = code;
        this.name = name;
        this.line = line;
        this.status = status;
        this.installedAt = installedAt;
        this.manufacturer = manufacturer;
        this.model = model;
    }

    // Constructor χωρίς id, για insert
    public Machine(String code, String name, String line,
                    String status, LocalDate installedAt,
                    String manufacturer, String model) {
        this(0, code, name, line, status, installedAt, manufacturer, model);
    }

    public int getId() { return id; }
    public String getCode() { return code; }
    public String getName() { return name; }
    public String getLine() { return line; }
    public String getStatus() { return status; }
    public LocalDate getInstalledAt() { return installedAt; }
    public String getManufacturer() { return manufacturer; }
    public String getModel() { return model; }

    public void setId(int id) { this.id = id; }

    @Override
    public String toString() {
        return "Machine{" +
                "id=" + id +
                ", code='" + code + '\'' +
                ", name='" + name + '\'' +
                ", line='" + line + '\'' +
                ", status='" + status + '\'' +
                ", installedAt=" + installedAt +
                ", manufacturer='" + manufacturer + '\'' +
                ", model='" + model + '\'' +
                '}';
    }
}