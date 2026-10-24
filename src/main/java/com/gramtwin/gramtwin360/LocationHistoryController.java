package com.gramtwin.gramtwin360;

import java.util.Map;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LocationHistoryController {
    private final LocationShareLogRepository locationShareLogRepository;

    public LocationHistoryController(LocationShareLogRepository locationShareLogRepository) {
        this.locationShareLogRepository = locationShareLogRepository;
    }

    @PostMapping("/api/location-history")
    public ResponseEntity<?> saveLocationHistory(@RequestBody LocationHistoryRequest request,
                                                  HttpSession session) {
        Object sessionUserId = session.getAttribute("loggedInUserId");
        if (!(sessionUserId instanceof Number)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("saved", false, "message", "Please log in to save location history."));
        }
        if (request.latitude == null || request.longitude == null
                || !Double.isFinite(request.latitude) || !Double.isFinite(request.longitude)
                || request.latitude < -90 || request.latitude > 90
                || request.longitude < -180 || request.longitude > 180
                || !Boolean.TRUE.equals(request.consentGiven)) {
            return ResponseEntity.badRequest()
                    .body(Map.of("saved", false, "message", "Valid coordinates and user consent are required."));
        }

        LocationShareLog log = new LocationShareLog();
        log.setUserId(((Number) sessionUserId).longValue());
        log.setRecipientPhone(clean(request.recipientPhone, 255));
        log.setLatitude(request.latitude);
        log.setLongitude(request.longitude);
        log.setConsentGiven(true);
        log.setShareStatus(clean(request.shareStatus, 50));
        locationShareLogRepository.save(log);
        return ResponseEntity.ok(Map.of("saved", true));
    }

    private String clean(String value, int maxLength) {
        if (value == null || value.isBlank()) return "Not specified";
        String cleaned = value.trim();
        return cleaned.length() > maxLength ? cleaned.substring(0, maxLength) : cleaned;
    }

    public static class LocationHistoryRequest {
        public Double latitude;
        public Double longitude;
        public String recipientPhone;
        public Boolean consentGiven;
        public String shareStatus;
    }
}
