package com.zinigo.travel.wallet;

import com.zinigo.travel.common.CorporateProfile;
import com.zinigo.travel.common.InMemoryStore;
import jakarta.validation.constraints.NotNull;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/wallets")
public class WalletController {

    private final InMemoryStore store;

    public WalletController(InMemoryStore store) {
        this.store = store;
    }

    @PostMapping("/{corporateId}/load")
    public CorporateProfile loadAmount(@PathVariable UUID corporateId, @RequestBody LoadWalletRequest request) {
        CorporateProfile current = store.corporates().get(corporateId);
        BigDecimal updated = current.walletBalance().add(request.amount());
        CorporateProfile updatedProfile = current.withWalletBalance(updated);
        store.corporates().put(corporateId, updatedProfile);
        return updatedProfile;
    }

    @GetMapping("/{corporateId}")
    public Map<String, Object> wallet(@PathVariable UUID corporateId) {
        CorporateProfile profile = store.corporates().get(corporateId);
        return Map.of(
                "corporateId", corporateId,
                "walletBalance", profile.walletBalance(),
                "creditLimit", profile.creditLimit(),
                "nextPayoutDate", profile.nextPayoutDate(),
                "payoutCycleDays", profile.payoutCycleDays()
        );
    }

    public record LoadWalletRequest(@NotNull BigDecimal amount) {}
}
