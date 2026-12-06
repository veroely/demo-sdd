package com.example.demo.domain;

import com.example.demo.infrastructure.CustomerRepository;

public class CustomerService {

    private final CustomerRepository repository;

    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
    }
}
