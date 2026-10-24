package com.gramtwin.gramtwin360;

import java.time.LocalDateTime;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "location_share_logs")
public class LocationShareLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id")
    private Long userId;

    @Column(name = "recipient_phone", length = 255)
    private String recipientPhone;

    @Column(nullable = false)
    private Double latitude;

    @Column(nullable = false)
    private Double longitude;

    @Column(name = "shared_at", nullable = false)
    private LocalDateTime sharedAt;

    @Column(name = "consent_given", nullable = false)
    private Boolean consentGiven;

    @Column(name = "share_status", length = 50)
    private String shareStatus;

    public LocationShareLog() {}

    @PrePersist
    public void setTimestamp() {
        if (sharedAt == null) sharedAt = LocalDateTime.now();
    }

    public void setUserId(Long userId) { this.userId = userId; }
    public void setRecipientPhone(String recipientPhone) { this.recipientPhone = recipientPhone; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }
    public void setConsentGiven(Boolean consentGiven) { this.consentGiven = consentGiven; }
    public void setShareStatus(String shareStatus) { this.shareStatus = shareStatus; }
}
