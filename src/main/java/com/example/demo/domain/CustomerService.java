package com.example.demo.domain;

import com.example.demo.infrastructure.CustomerRepository;

import lombok.RequiredArgsConstructor;
@Service
public class CustomerService {

    private final CustomerRepository repository;

    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
    }
}
