package com.zinigo.travel.corporate;

import com.zinigo.travel.common.*;
import com.zinigo.travel.quote.QuoteRequest;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/corporates")
public class CorporateController {

    private final InMemoryStore store;

    public CorporateController(InMemoryStore store) {
        this.store = store;
    }

    @PostMapping("/{corporateId}/sub-users")
    @ResponseStatus(HttpStatus.CREATED)
    public UserAccount createSubUser(@PathVariable UUID corporateId, @RequestBody SubUserRequest request) {
        UserAccount subUser = new UserAccount(UUID.randomUUID(), request.name(), request.email(), Role.CORPORATE_STAFF,
                corporateId, corporateId, KycStatus.APPROVED);
        store.users().put(subUser.id(), subUser);
        return subUser;
    }

    @GetMapping("/{corporateId}/services")
    public List<String> availableServiceCatalog(@PathVariable UUID corporateId) {
        return List.of("Flight Booking", "Hotel Booking", "Tour Packages", "Transport", "Guide Services");
    }

    @PostMapping("/{corporateId}/quotes")
    @ResponseStatus(HttpStatus.CREATED)
    public QuoteRequest requestQuote(@PathVariable UUID corporateId, @RequestBody CorporateQuoteRequest request) {
        QuoteRequest quote = new QuoteRequest(UUID.randomUUID(), corporateId, request.requestedBy(), request.serviceType(),
                request.requirements(), QuoteStatus.REQUESTED, null, null, LocalDateTime.now());
        store.quotes().put(quote.id(), quote);
        return quote;
    }

    public record SubUserRequest(@NotBlank String name, @NotBlank String email) {}

    public record CorporateQuoteRequest(
            @NotNull UUID requestedBy,
            @NotBlank String serviceType,
            @NotBlank String requirements
    ) {}
}
