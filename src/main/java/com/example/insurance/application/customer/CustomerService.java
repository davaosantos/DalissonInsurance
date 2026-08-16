package com.example.insurance.application.customer;

import com.example.insurance.domain.customer.Customer;
import com.example.insurance.domain.customer.CustomerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class CustomerService {

    private final CustomerRepository repository;

    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public Customer create(String name, String document, String email) {
        if (repository.existsByDocument(document)) {
            throw new IllegalArgumentException("Document already registered");
        }

        if (repository.existsByEmail(email)) {
            throw new IllegalArgumentException("Email already registered");
        }

        return repository.save(new Customer(name, document, email));
    }

    @Transactional(readOnly = true)
    public Customer findById(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Customer not found"));
    }
}
