package com.example.ticketing.service;

import com.example.ticketing.dto.dashboard.ServiceDto;
import com.example.ticketing.entities.ServiceEntity;
import com.example.ticketing.entities.Ticket;
import com.example.ticketing.enums.TicketStatus;
import com.example.ticketing.exceptions.ResourceNotFoundException;
import com.example.ticketing.repository.ServiceRepository;
import com.example.ticketing.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ServiceService {
    private final ServiceRepository serviceRepository;
    private final TicketRepository ticketRepository;

    public Optional<List<ServiceEntity>> getServices() {
        return Optional.of(serviceRepository.findAll());
    }

    public List<ServiceEntity> getAll() {
        return serviceRepository.findAll();
    }

    public ServiceEntity updateService(Long id, ServiceEntity service) {
        ServiceEntity existingService = serviceRepository.findById(id).orElse(null);
        if (existingService == null) {
            throw new ResourceNotFoundException("Service Not found");
        }
        if(service.getNameEn() != null) {
            existingService.setNameEn(service.getNameEn());
        }
        if(service.getNameAr() != null) {
            existingService.setNameAr(service.getNameAr());
        }
        if(service.getServiceType() != null) {
            existingService.setServiceType(service.getServiceType());
        }
        if (service.getIsActive() != null)
        {
            existingService.setIsActive(service.getIsActive());
        }
        if(service.getMaxServiceTimeSec() != null) {
            existingService.setMaxServiceTimeSec(service.getMaxServiceTimeSec());
        }
        if(service.getMaxWaitingTimeSec() != null) {
            existingService.setMaxWaitingTimeSec(service.getMaxWaitingTimeSec());
        }
        if(service.getMinServiceTimeAfterHoldSec() != null) {
            existingService.setMinServiceTimeAfterHoldSec(service.getMinServiceTimeAfterHoldSec());
        }
        if(service.getSymbol()!= null) {
            existingService.setSymbol(service.getSymbol());
        }
        if(service.getMinServiceTimeSec() != null) {
            existingService.setMinServiceTimeSec(service.getMinServiceTimeSec());
        }

        return serviceRepository.save(existingService);
    }

    public ServiceEntity deleteService(Long id) {
        ServiceEntity existingService = serviceRepository.findById(id).orElse(null);
        if (existingService == null) {
            throw new ResourceNotFoundException("Service Not found");
        }
        // Errors: 422 if service has tickets currently WAITING/CALLED/SERVING.
        List<Ticket> tickets = ticketRepository.findByServiceId(id);
        if (!tickets.isEmpty() &&  tickets.stream().anyMatch(
                ticket -> ticket.getStatus() == TicketStatus.WAITING ||
                        ticket.getStatus() == TicketStatus.CALLED ||
                        ticket.getStatus() == TicketStatus.SERVING)) {
            throw new ResourceNotFoundException("Service has tickets currently WAITING/CALLED/SERVING");
        }

        existingService.setIsActive(false);
        return serviceRepository.save(existingService);
    }

    public ServiceEntity create(ServiceDto service) {
        ServiceEntity newService = new ServiceEntity();

        newService.setServiceType(service.getServiceType());
        newService.setSymbol(service.getSymbol());
        newService.setNameEn(service.getNameEn());
        newService.setNameAr(service.getNameAr());
        newService.setMinServiceTimeSec(service.getMinServiceTimeSec());
        newService.setMinServiceTimeAfterHoldSec(service.getMinServiceTimeAfterHoldSec());
        newService.setMaxServiceTimeSec(service.getMaxServiceTimeSec());
        newService.setMaxWaitingTimeSec(service.getMaxWaitingTimeSec());

        return serviceRepository.save(newService);
    }
}
