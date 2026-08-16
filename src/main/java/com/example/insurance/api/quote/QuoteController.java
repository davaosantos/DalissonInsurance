package com.example.insurance.api.quote;

import com.example.insurance.application.quote.QuoteService;
import com.example.insurance.domain.quote.CoverageType;
import com.example.insurance.domain.quote.Quote;
import com.example.insurance.domain.quote.QuoteStatus;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

@RestController
@RequestMapping("/api/quotes")
public class QuoteController {

    private final QuoteService service;

    public QuoteController(QuoteService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public QuoteResponse create(@Valid @RequestBody CreateQuoteRequest request) {
        return toResponse(service.create(
                request.customerId(),
                request.vehicleId(),
                request.coverageType()
        ));
    }

    @GetMapping("/{id}")
    public QuoteResponse findById(@PathVariable UUID id) {
        return toResponse(service.findById(id));
    }

    private QuoteResponse toResponse(Quote quote) {
        return new QuoteResponse(
                quote.getId(),
                quote.getCustomer().getId(),
                quote.getVehicle().getId(),
                quote.getCoverageType(),
                quote.getPremium(),
                quote.getStatus(),
                quote.getCreatedAt(),
                quote.getExpiresAt()
        );
    }

    public record CreateQuoteRequest(
            @NotNull UUID customerId,
            @NotNull UUID vehicleId,
            @NotNull CoverageType coverageType
    ) {}

    public record QuoteResponse(
            UUID id,
            UUID customerId,
            UUID vehicleId,
            CoverageType coverageType,
            BigDecimal premium,
            QuoteStatus status,
            OffsetDateTime createdAt,
            OffsetDateTime expiresAt
    ) {}
}
