package com.example.insurance.application.vehicle;

import com.example.insurance.application.customer.CustomerService;
import com.example.insurance.domain.customer.Customer;
import com.example.insurance.domain.vehicle.Vehicle;
import com.example.insurance.domain.vehicle.VehicleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
public class VehicleService {

    private final VehicleRepository repository;
    private final CustomerService customerService;

    public VehicleService(VehicleRepository repository, CustomerService customerService) {
        this.repository = repository;
        this.customerService = customerService;
    }

    @Transactional
    public Vehicle create(UUID customerId, String plate, String brand, String model,
                           Integer manufactureYear, Integer modelYear, BigDecimal value) {
        if (repository.existsByPlate(plate)) {
            throw new IllegalArgumentException("Plate already registered");
        }

        Customer customer = customerService.findById(customerId);

        return repository.save(
                new Vehicle(customer, plate, brand, model, manufactureYear, modelYear, value)
        );
    }

    @Transactional(readOnly = true)
    public Vehicle findById(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Vehicle not found"));
    }

    @Transactional(readOnly = true)
    public List<Vehicle> findByCustomer(UUID customerId) {
        return repository.findByCustomerId(customerId);
    }
}
