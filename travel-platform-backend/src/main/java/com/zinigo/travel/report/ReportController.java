package com.zinigo.travel.report;

import com.zinigo.travel.booking.BookingRecord;
import com.zinigo.travel.common.InMemoryStore;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/reports")
public class ReportController {

    private final InMemoryStore store;

    public ReportController(InMemoryStore store) {
        this.store = store;
    }

    @GetMapping("/corporates/{corporateId}/expenses")
    public Map<String, Object> corporateExpense(@PathVariable UUID corporateId) {
        var bookings = store.bookings().values().stream()
                .filter(b -> corporateId.equals(b.organizationId()))
                .toList();

        BigDecimal total = bookings.stream()
                .map(BookingRecord::amount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return Map.of(
                "corporateId", corporateId,
                "totalExpense", total,
                "totalBookings", bookings.size(),
                "userWiseExpense", "To be enhanced with user-level mapping in persistence layer"
        );
    }
}
