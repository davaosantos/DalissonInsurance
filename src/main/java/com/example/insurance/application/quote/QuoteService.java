package com.example.insurance.application.quote;

import com.example.insurance.application.customer.CustomerService;
import com.example.insurance.application.vehicle.VehicleService;
import com.example.insurance.domain.customer.Customer;
import com.example.insurance.domain.quote.CoverageType;
import com.example.insurance.domain.quote.Quote;
import com.example.insurance.domain.quote.QuoteRepository;
import com.example.insurance.domain.vehicle.Vehicle;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.OffsetDateTime;
import java.util.UUID;

@Service
public class QuoteService {

    private final QuoteRepository repository;
    private final CustomerService customerService;
    private final VehicleService vehicleService;

    public QuoteService(QuoteRepository repository,
                        CustomerService customerService,
                        VehicleService vehicleService) {
        this.repository = repository;
        this.customerService = customerService;
        this.vehicleService = vehicleService;
    }

    @Transactional
    public Quote create(UUID customerId, UUID vehicleId, CoverageType coverageType) {
        Customer customer = customerService.findById(customerId);
        Vehicle vehicle = vehicleService.findById(vehicleId);

        if (!vehicle.getCustomer().getId().equals(customer.getId())) {
            throw new IllegalArgumentException("Vehicle does not belong to customer");
        }

        BigDecimal rate = coverageType == CoverageType.COMPREHENSIVE
                ? new BigDecimal("0.06")
                : new BigDecimal("0.025");

        BigDecimal premium = vehicle.getValue()
                .multiply(rate)
                .setScale(2, RoundingMode.HALF_UP);

        return repository.save(
                Quote.create(
                        customer,
                        vehicle,
                        coverageType,
                        premium,
                        OffsetDateTime.now().plusDays(7)
                )
        );
    }

    @Transactional(readOnly = true)
    public Quote findById(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Quote not found"));
    }
}
