package com.zinigo.travel.quote;

import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/quotes")
public class QuoteController {

    private final QuoteService quoteService;

    public QuoteController(QuoteService quoteService) {
        this.quoteService = quoteService;
    }

    @PostMapping("/{quoteId}/accept")
    public QuoteRequest accept(@PathVariable UUID quoteId) {
        return quoteService.acceptQuote(quoteId);
    }
}
