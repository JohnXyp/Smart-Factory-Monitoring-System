package main.java.com.sfms.domain;

import java.time.LocalDateTime;

public class QualityInspection {

    private int id;
    private String batchCode;
    private String line;
    private LocalDateTime inspectedAtRaw;
    private int accepted;
    private int rejected;
    private String inspector;
    private String remarks;

    public QualityInspection(int id,
                                String batchCode,
                                String line,
                                LocalDateTime inspectedAtRaw,
                                int accepted,
                                int rejected,
                                String inspector,
                                String remarks) {
        this.id = id;
        this.batchCode = batchCode;
        this.line = line;
        this.inspectedAtRaw = inspectedAtRaw;
        this.accepted = accepted;
        this.rejected = rejected;
        this.inspector = inspector;
        this.remarks = remarks;
    }

    public int getId() {
        return id;
    }

    public String getBatchCode() {
        return batchCode;
    }

    public String getLine() {
        return line;
    }

    // Χρησιμοποιείται από το TableView (στήλη colInspectedAt)
    public String getInspectedAt() {
        return inspectedAtRaw != null ? inspectedAtRaw.toString() : "";
    }

    public LocalDateTime getInspectedAtRaw() {
        return inspectedAtRaw;
    }

    public int getAccepted() {
        return accepted;
    }

    public int getRejected() {
        return rejected;
    }

    public String getInspector() {
        return inspector;
    }

    public String getRemarks() {
        return remarks;
    }
}