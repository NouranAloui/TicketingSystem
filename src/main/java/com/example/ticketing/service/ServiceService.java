package com.example.ticketing.service;

import com.example.ticketing.entities.ServiceEntity;
import com.example.ticketing.repository.ServiceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ServiceService {
    private final ServiceRepository serviceRepository;


    public Optional<List<ServiceEntity>> getServices() {
        return Optional.of(serviceRepository.findAll());
    }
}
