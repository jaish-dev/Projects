package com.zinigo.travel.notification;

import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/notifications")
public class NotificationController {

    @PostMapping("/booking-status")
    public Map<String, Object> bookingStatusNotification(@RequestBody Map<String, String> request) {
        return Map.of(
                "notificationId", UUID.randomUUID(),
                "channel", request.getOrDefault("channel", "EMAIL"),
                "status", "QUEUED",
                "providerHint", "DLT/SMTP integration placeholder"
        );
    }
}
