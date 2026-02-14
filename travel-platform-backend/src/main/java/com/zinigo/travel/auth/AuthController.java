package com.zinigo.travel.auth;

import com.zinigo.travel.common.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final InMemoryStore store;

    public AuthController(InMemoryStore store) {
        this.store = store;
    }

    @PostMapping("/corporate/register")
    @ResponseStatus(HttpStatus.CREATED)
    public UserAccount registerCorporate(@RequestBody CorporateRegistrationRequest request) {
        UUID id = UUID.randomUUID();
        UserAccount account = new UserAccount(id, request.name(), request.email(), Role.CORPORATE_MAIN_ADMIN, null, id, KycStatus.PENDING);
        store.users().put(id, account);
        store.corporates().put(id, new CorporateProfile(id, request.companyName(), request.gstNumber(), request.payoutCycleDays(),
                request.creditLimit(), BigDecimal.ZERO, LocalDate.now().plusDays(request.payoutCycleDays())));
        return account;
    }

    @PostMapping("/agent/register")
    @ResponseStatus(HttpStatus.CREATED)
    public UserAccount registerAgent(@RequestBody AgentRegistrationRequest request) {
        UUID id = UUID.randomUUID();
        UserAccount account = new UserAccount(id, request.name(), request.email(), Role.AGENT_ADMIN, null, id, KycStatus.PENDING);
        store.users().put(id, account);
        store.agents().put(id, new AgentProfile(id, request.agencyName(), request.relationshipManager(), request.supportEmail()));
        return account;
    }

    public record CorporateRegistrationRequest(
            @NotBlank String name,
            @Email String email,
            @NotBlank String companyName,
            @NotBlank String gstNumber,
            @NotNull Integer payoutCycleDays,
            @NotNull BigDecimal creditLimit
    ) {}

    public record AgentRegistrationRequest(
            @NotBlank String name,
            @Email String email,
            @NotBlank String agencyName,
            @NotBlank String relationshipManager,
            @Email String supportEmail
    ) {}
}
