package com.example.insurance.api.vehicle;

import com.example.insurance.application.vehicle.VehicleService;
import com.example.insurance.domain.vehicle.Vehicle;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    private final VehicleService service;

    public VehicleController(VehicleService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VehicleResponse create(@Valid @RequestBody CreateVehicleRequest request) {
        return toResponse(service.create(
                request.customerId(),
                request.plate(),
                request.brand(),
                request.model(),
                request.manufactureYear(),
                request.modelYear(),
                request.value()
        ));
    }

    @GetMapping("/{id}")
    public VehicleResponse findById(@PathVariable UUID id) {
        return toResponse(service.findById(id));
    }

    @GetMapping
    public List<VehicleResponse> findByCustomer(@RequestParam UUID customerId) {
        return service.findByCustomer(customerId).stream().map(this::toResponse).toList();
    }

    private VehicleResponse toResponse(Vehicle vehicle) {
        return new VehicleResponse(
                vehicle.getId(),
                vehicle.getCustomer().getId(),
                vehicle.getPlate(),
                vehicle.getBrand(),
                vehicle.getModel(),
                vehicle.getManufactureYear(),
                vehicle.getModelYear(),
                vehicle.getValue(),
                vehicle.getCreatedAt()
        );
    }

    public record CreateVehicleRequest(
            @NotNull UUID customerId,
            @NotBlank String plate,
            @NotBlank String brand,
            @NotBlank String model,
            @NotNull @Min(1900) Integer manufactureYear,
            @NotNull @Min(1900) Integer modelYear,
            @NotNull @Positive BigDecimal value
    ) {}

    public record VehicleResponse(
            UUID id,
            UUID customerId,
            String plate,
            String brand,
            String model,
            Integer manufactureYear,
            Integer modelYear,
            BigDecimal value,
            OffsetDateTime createdAt
    ) {}
}
