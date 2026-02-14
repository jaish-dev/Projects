package com.zinigo.travel.booking;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record BookingRecord(
        UUID id,
        UUID organizationId,
        UUID quoteId,
        String serviceType,
        BigDecimal amount,
        LocalDateTime bookedAt
) {
}
