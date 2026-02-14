package com.zinigo.travel.admin;

import com.zinigo.travel.booking.BookingRecord;
import com.zinigo.travel.common.*;
import com.zinigo.travel.quote.QuoteRequest;
import com.zinigo.travel.quote.QuoteService;
import jakarta.validation.constraints.NotNull;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/admin")
public class AdminController {

    private final InMemoryStore store;
    private final QuoteService quoteService;

    public AdminController(InMemoryStore store, QuoteService quoteService) {
        this.store = store;
        this.quoteService = quoteService;
    }

    @GetMapping("/users")
    public List<UserAccount> users() {
        return store.users().values().stream().toList();
    }

    @PatchMapping("/users/{userId}/kyc")
    public UserAccount manageKyc(@PathVariable UUID userId, @RequestParam KycStatus status) {
        UserAccount existing = store.users().get(userId);
        UserAccount updated = new UserAccount(existing.id(), existing.name(), existing.email(), existing.role(), existing.parentAccountId(), existing.organizationId(), status);
        store.users().put(userId, updated);
        return updated;
    }

    @GetMapping("/quotes")
    public List<QuoteRequest> allQuotes() {
        return store.quotes().values().stream().toList();
    }

    @PostMapping("/quotes/{quoteId}/respond")
    public QuoteRequest respondToQuote(@PathVariable UUID quoteId, @RequestBody AdminQuoteResponse request) {
        return quoteService.respondToQuote(quoteId, request.amount(), request.serviceDetails());
    }

    @GetMapping("/corporates/payouts")
    public List<Map<String, Object>> corporatePayouts() {
        return store.corporates().values().stream()
                .map(c -> Map.of("corporateId", c.corporateId(), "nextPayoutDate", c.nextPayoutDate(), "cycleDays", c.payoutCycleDays()))
                .toList();
    }

    @GetMapping("/bookings")
    public List<BookingRecord> allBookings() {
        return store.bookings().values().stream().toList();
    }

    public record AdminQuoteResponse(@NotNull java.math.BigDecimal amount, @NotNull String serviceDetails) {}
}
