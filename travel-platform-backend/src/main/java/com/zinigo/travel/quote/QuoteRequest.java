package com.zinigo.travel.quote;

import com.zinigo.travel.common.QuoteStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record QuoteRequest(
        UUID id,
        UUID organizationId,
        UUID requestedBy,
        String serviceType,
        String requirements,
        QuoteStatus status,
        BigDecimal offeredAmount,
        String offeredDetails,
        LocalDateTime createdAt
) {
    public QuoteRequest withQuote(BigDecimal amount, String details) {
        return new QuoteRequest(id, organizationId, requestedBy, serviceType, requirements, QuoteStatus.QUOTED, amount, details, createdAt);
    }

    public QuoteRequest withStatus(QuoteStatus newStatus) {
        return new QuoteRequest(id, organizationId, requestedBy, serviceType, requirements, newStatus, offeredAmount, offeredDetails, createdAt);
    }
}
