package model;

import java.sql.Timestamp;

public class Complaint {
    private int id;
    private int userId;
    private String category;
    private String description;
    private String status;
    private Timestamp createdAt;

    public Complaint(int userId, String category, String description) {
        this.userId = userId;
        this.category = category;
        this.description = description;
        this.status = "Pending";
    }

    // Getters and Setters
    public int getId() { return id; }
    public int getUserId() { return userId; }
    public String getCategory() { return category; }
    public String getDescription() { return description; }
    public String getStatus() { return status; }
    public Timestamp getCreatedAt() { return createdAt; }
}
