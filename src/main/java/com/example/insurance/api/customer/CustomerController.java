package com.example.insurance.api.customer;

import com.example.insurance.application.customer.CustomerService;
import com.example.insurance.domain.customer.Customer;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.OffsetDateTime;
import java.util.UUID;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CustomerResponse create(@Valid @RequestBody CreateCustomerRequest request) {
        Customer customer = service.create(request.name(), request.document(), request.email());
        return toResponse(customer);
    }

    @GetMapping("/{id}")
    public CustomerResponse findById(@PathVariable UUID id) {
        return toResponse(service.findById(id));
    }

    private CustomerResponse toResponse(Customer customer) {
        return new CustomerResponse(
                customer.getId(),
                customer.getName(),
                customer.getDocument(),
                customer.getEmail(),
                customer.getCreatedAt()
        );
    }

    public record CreateCustomerRequest(
            @NotBlank String name,
            @NotBlank String document,
            @NotBlank @Email String email
    ) {}

    public record CustomerResponse(
            UUID id,
            String name,
            String document,
            String email,
            OffsetDateTime createdAt
    ) {}
}
