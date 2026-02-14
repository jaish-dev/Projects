package com.zinigo.travel.support;

import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/support")
public class SupportController {

    @PostMapping("/tickets")
    public Map<String, Object> createTicket(@RequestBody Map<String, String> request) {
        return Map.of(
                "ticketId", UUID.randomUUID(),
                "topic", request.getOrDefault("topic", "GENERAL"),
                "status", "OPEN",
                "channel", request.getOrDefault("channel", "CHATBOT")
        );
    }
}
