package com.zinigo.travel.agent;

import com.zinigo.travel.common.InMemoryStore;
import com.zinigo.travel.common.KycStatus;
import com.zinigo.travel.common.Role;
import com.zinigo.travel.common.UserAccount;
import com.zinigo.travel.inventory.InventoryItem;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/agents")
public class AgentController {

    private final InMemoryStore store;

    public AgentController(InMemoryStore store) {
        this.store = store;
    }

    @PostMapping("/{agentId}/sub-users")
    @ResponseStatus(HttpStatus.CREATED)
    public UserAccount addSubUser(@PathVariable UUID agentId, @RequestBody AgentSubUserRequest request) {
        UserAccount user = new UserAccount(UUID.randomUUID(), request.name(), request.email(), Role.AGENT_STAFF, agentId, agentId, KycStatus.APPROVED);
        store.users().put(user.id(), user);
        return user;
    }

    @GetMapping("/{agentId}/inventory")
    public List<InventoryItem> getLiveInventory(@PathVariable UUID agentId) {
        return store.inventory();
    }

    @GetMapping("/{agentId}/custom-offers")
    public List<Map<String, String>> customOffers(@PathVariable UUID agentId) {
        return List.of(
                Map.of("offer", "Corporate Goa Package", "discount", "12%", "type", "HOTEL+TRANSFER"),
                Map.of("offer", "Monsoon Group Booking", "discount", "15%", "type", "HOTEL")
        );
    }

    @PostMapping("/{agentId}/bulk-bookings")
    public Map<String, Object> createBulkBooking(@PathVariable UUID agentId, @RequestBody BulkBookingRequest request) {
        return Map.of(
                "status", "CONFIRMED",
                "rooms", request.rooms(),
                "transportUnits", request.transportUnits(),
                "guideUnits", request.guideUnits(),
                "roomingListUploaded", request.roomingListReference()
        );
    }

    public record AgentSubUserRequest(@NotBlank String name, @NotBlank String email) {}

    public record BulkBookingRequest(int rooms, int transportUnits, int guideUnits, String roomingListReference) {}
}
