package main.java.com.sfms.domain;

import java.time.LocalDateTime;

public class AlertLog {

    private int id;
    private String source;
    private Integer refId;
    private String level;
    private String message;
    private LocalDateTime createdAt;

    public AlertLog(int id,
                    String source,
                    Integer refId,
                    String level,
                    String message,
                    LocalDateTime createdAt) {
        this.id = id;
        this.source = source;
        this.refId = refId;
        this.level = level;
        this.message = message;
        this.createdAt = createdAt;
    }

    public int getId() {
        return id;
    }

    public String getSource() {
        return source;
    }

    public Integer getRefId() {
        return refId;
    }

    public String getLevel() {
        return level;
    }

    public String getMessage() {
        return message;
    }

    /**
     * Χρησιμοποιείται από το TableView (στήλη colAlertCreatedAt)
     */
    public String getCreatedAt() {
        return createdAt != null ? createdAt.toString() : "";
    }

    // Αν θέλεις να έχεις πρόσβαση στο raw LocalDateTime
    public LocalDateTime getCreatedAtRaw() {
        return createdAt;
    }

    @Override
    public String toString() {
        return "AlertLog{" +
                "id=" + id +
                ", source='" + source + '\'' +
                ", refId=" + refId +
                ", level='" + level + '\'' +
                ", message='" + message + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}