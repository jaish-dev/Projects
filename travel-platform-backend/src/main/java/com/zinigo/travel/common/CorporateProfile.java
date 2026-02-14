package com.zinigo.travel.common;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record CorporateProfile(
        UUID corporateId,
        String companyName,
        String gstNumber,
        int payoutCycleDays,
        BigDecimal creditLimit,
        BigDecimal walletBalance,
        LocalDate nextPayoutDate
) {
    public CorporateProfile withWalletBalance(BigDecimal newBalance) {
        return new CorporateProfile(corporateId, companyName, gstNumber, payoutCycleDays, creditLimit, newBalance, nextPayoutDate);
    }
}
