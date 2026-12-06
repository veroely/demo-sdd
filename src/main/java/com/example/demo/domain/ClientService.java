package com.example.demo.domain;

import com.example.demo.infrastructure.CustomerRepository;

import lombok.RequiredArgsConstructor;
@Service
public class ClientService {

    private final CustomerRepository repository;

    public ClientService(CustomerRepository repository) {
        this.repository = repository;
    }
}
