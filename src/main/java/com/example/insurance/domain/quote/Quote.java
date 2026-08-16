package com.example.insurance.domain.quote;

import com.example.insurance.domain.customer.Customer;
import com.example.insurance.domain.vehicle.Vehicle;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "quotes")
public class Quote {

    @Id
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "vehicle_id", nullable = false)
    private Vehicle vehicle;

    @Enumerated(EnumType.STRING)
    @Column(name = "coverage_type", nullable = false, length = 40)
    private CoverageType coverageType;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal premium;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private QuoteStatus status;

    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt;

    @Column(name = "expires_at", nullable = false)
    private OffsetDateTime expiresAt;

    // Usado pelo JPA/Hibernate
    protected Quote() {
    }

    // Usado somente pela Static Factory
    private Quote(
            Customer customer,
            Vehicle vehicle,
            CoverageType coverageType,
            BigDecimal premium,
            OffsetDateTime expiresAt) {

        this.id = UUID.randomUUID();
        this.customer = customer;
        this.vehicle = vehicle;
        this.coverageType = coverageType;
        this.premium = premium;
        this.status = QuoteStatus.CREATED;
        this.createdAt = OffsetDateTime.now();
        this.expiresAt = expiresAt;
    }

    // Static Factory Method
    public static Quote create(
            Customer customer,
            Vehicle vehicle,
            CoverageType coverageType,
            BigDecimal premium,
            OffsetDateTime expiresAt) {

        if (customer == null) {
            throw new IllegalArgumentException("Customer is required");
        }

        if (vehicle == null) {
            throw new IllegalArgumentException("Vehicle is required");
        }

        if (coverageType == null) {
            throw new IllegalArgumentException("Coverage type is required");
        }

        if (premium == null || premium.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Premium must be greater than zero"
            );
        }

        if (expiresAt == null || expiresAt.isBefore(OffsetDateTime.now())) {
            throw new IllegalArgumentException(
                    "Quote expiration date must be in the future"
            );
        }

        return new Quote(
                customer,
                vehicle,
                coverageType,
                premium,
                expiresAt
        );
    }

    public UUID getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public CoverageType getCoverageType() {
        return coverageType;
    }

    public BigDecimal getPremium() {
        return premium;
    }

    public QuoteStatus getStatus() {
        return status;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public OffsetDateTime getExpiresAt() {
        return expiresAt;
    }
}