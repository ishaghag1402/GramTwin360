package com.gramtwin.gramtwin360;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "infrastructure_reports")
public class InfrastructureReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String reporterName;
    private String contact;
    private String category;
    private String priority;
    private String location;

    @Column(length = 2000)
    private String description;

    private LocalDateTime createdAt;

    @PrePersist
    public void onCreate() {
        createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public String getReporterName() { return reporterName; }
    public void setReporterName(String value) { reporterName = value; }
    public String getContact() { return contact; }
    public void setContact(String value) { contact = value; }
    public String getCategory() { return category; }
    public void setCategory(String value) { category = value; }
    public String getPriority() { return priority; }
    public void setPriority(String value) { priority = value; }
    public String getLocation() { return location; }
    public void setLocation(String value) { location = value; }
    public String getDescription() { return description; }
    public void setDescription(String value) { description = value; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}