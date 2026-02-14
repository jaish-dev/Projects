package com.zinigo.travel.common;

import com.zinigo.travel.booking.BookingRecord;
import com.zinigo.travel.inventory.InventoryItem;
import com.zinigo.travel.quote.QuoteRequest;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class InMemoryStore {

    private final Map<UUID, UserAccount> users = new ConcurrentHashMap<>();
    private final Map<UUID, CorporateProfile> corporates = new ConcurrentHashMap<>();
    private final Map<UUID, AgentProfile> agents = new ConcurrentHashMap<>();
    private final Map<UUID, QuoteRequest> quotes = new ConcurrentHashMap<>();
    private final Map<UUID, BookingRecord> bookings = new ConcurrentHashMap<>();
    private final List<InventoryItem> inventory = new java.util.concurrent.CopyOnWriteArrayList<>();

    @PostConstruct
    void seedData() {
        inventory.add(new InventoryItem("HTL-1022", "HOTEL", "Sea Crown Resort", "Goa", 42, true));
        inventory.add(new InventoryItem("VHC-339", "VEHICLE", "Innova Crysta Fleet", "Delhi", 15, true));
        inventory.add(new InventoryItem("GID-919", "GUIDE", "Heritage Walk Guide Team", "Jaipur", 6, true));

        UUID agentId = UUID.randomUUID();
        users.put(agentId, new UserAccount(agentId, "Demo Agent", "agent@zinigo.com", Role.AGENT_ADMIN, null, agentId, KycStatus.APPROVED));
        agents.put(agentId, new AgentProfile(agentId, "SmartRoutes Pvt Ltd", "Anaya Kapoor", "agent-support@zinigo.com"));

        UUID adminId = UUID.randomUUID();
        users.put(adminId, new UserAccount(adminId, "Zinigo Admin", "admin@zinigo.com", Role.ZINIGO_ADMIN, null, null, KycStatus.APPROVED));

        UUID corpId = UUID.randomUUID();
        users.put(corpId, new UserAccount(corpId, "Acme Travel Admin", "corporate@acme.com", Role.CORPORATE_MAIN_ADMIN, null, corpId, KycStatus.APPROVED));
        corporates.put(corpId, new CorporateProfile(corpId, "Acme Corp", "22AAAAA0000A1Z5", 30,
                new BigDecimal("500000"), new BigDecimal("120000"), LocalDate.now().plusDays(30)));
    }

    public Map<UUID, UserAccount> users() { return users; }
    public Map<UUID, CorporateProfile> corporates() { return corporates; }
    public Map<UUID, AgentProfile> agents() { return agents; }
    public Map<UUID, QuoteRequest> quotes() { return quotes; }
    public Map<UUID, BookingRecord> bookings() { return bookings; }
    public List<InventoryItem> inventory() { return inventory; }
}
