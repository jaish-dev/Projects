package com.zinigo.travel.quote;

import com.zinigo.travel.booking.BookingRecord;
import com.zinigo.travel.common.InMemoryStore;
import com.zinigo.travel.common.QuoteStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class QuoteService {

    private final InMemoryStore store;

    public QuoteService(InMemoryStore store) {
        this.store = store;
    }

    public QuoteRequest respondToQuote(UUID quoteId, java.math.BigDecimal amount, String details) {
        QuoteRequest current = store.quotes().get(quoteId);
        QuoteRequest quoted = current.withQuote(amount, details);
        store.quotes().put(quoteId, quoted);
        return quoted;
    }

    public QuoteRequest acceptQuote(UUID quoteId) {
        QuoteRequest current = store.quotes().get(quoteId);
        QuoteRequest accepted = current.withStatus(QuoteStatus.ACCEPTED);
        store.quotes().put(quoteId, accepted);

        BookingRecord booking = new BookingRecord(UUID.randomUUID(), accepted.organizationId(), quoteId,
                accepted.serviceType(), accepted.offeredAmount(), LocalDateTime.now());
        store.bookings().put(booking.id(), booking);

        QuoteRequest booked = accepted.withStatus(QuoteStatus.BOOKED);
        store.quotes().put(quoteId, booked);
        return booked;
    }
}
