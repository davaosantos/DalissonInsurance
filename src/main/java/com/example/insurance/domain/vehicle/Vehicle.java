package com.example.insurance.domain.vehicle;

import com.example.insurance.domain.customer.Customer;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "vehicles")
public class Vehicle {

    @Id
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @Column(nullable = false, unique = true, length = 10)
    private String plate;

    @Column(nullable = false, length = 80)
    private String brand;

    @Column(nullable = false, length = 100)
    private String model;

    @Column(name = "manufacture_year", nullable = false)
    private Integer manufactureYear;

    @Column(name = "model_year", nullable = false)
    private Integer modelYear;

    @Column(name = "vehicle_value", nullable = false, precision = 15, scale = 2)
    private BigDecimal value;

    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt;

    protected Vehicle() {
    }

    public Vehicle(Customer customer, String plate, String brand, String model,
                    Integer manufactureYear, Integer modelYear, BigDecimal value) {
        this.id = UUID.randomUUID();
        this.customer = customer;
        this.plate = plate;
        this.brand = brand;
        this.model = model;
        this.manufactureYear = manufactureYear;
        this.modelYear = modelYear;
        this.value = value;
        this.createdAt = OffsetDateTime.now();
    }

    public UUID getId() { return id; }
    public Customer getCustomer() { return customer; }
    public String getPlate() { return plate; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public Integer getManufactureYear() { return manufactureYear; }
    public Integer getModelYear() { return modelYear; }
    public BigDecimal getValue() { return value; }
    public OffsetDateTime getCreatedAt() { return createdAt; }
}
