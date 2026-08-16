package com.example.insurance.domain.customer;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CustomerRepository extends JpaRepository<Customer, UUID> {
    boolean existsByDocument(String document);
    boolean existsByEmail(String email);
}
