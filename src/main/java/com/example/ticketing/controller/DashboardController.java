package com.example.ticketing.controller;

import com.example.ticketing.dto.dashboard.CounterDto;
import com.example.ticketing.dto.dashboard.CreateCounterRequest;
import com.example.ticketing.dto.dashboard.ServiceDto;
import com.example.ticketing.entities.Counter;
import com.example.ticketing.entities.ServiceEntity;
import com.example.ticketing.service.CounterService;
import com.example.ticketing.service.ServiceService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
@AllArgsConstructor
public class DashboardController {

    final private ServiceService serviceService;
    final private CounterService counterService;

    //to create service not to get
    @PostMapping("/services")
    public ResponseEntity<ServiceEntity> createService(@RequestBody ServiceDto service) {
        ServiceEntity newService = serviceService.create(service);

        return ResponseEntity.status(HttpStatus.CREATED).body(newService);
    }

    @PutMapping("services/{id}")
    public ResponseEntity<ServiceEntity> updateService(@PathVariable Long id, @RequestBody ServiceEntity service) {
        ServiceEntity updatedService = serviceService.updateService(id, service);
        return ResponseEntity.ok(updatedService);
    }

    @DeleteMapping("services/{id}")
    public ResponseEntity<ServiceEntity> deleteService(@PathVariable Long id) {
        ServiceEntity deletedService = serviceService.deleteService(id);
        return ResponseEntity.ok(deletedService);
    }

    //            Counters
//    GET /api/counters — list all with current status & employee.
//            POST /api/counters — create.
//            PUT /api/counters/{id} — rename / force status change.
//            PUT /api/counters/{id}/services — assign which services a counter handles. Body: { "serviceIds": [1, 2, 6] } — replaces the counter_services rows for that counter.


    @GetMapping("/counters")
    public ResponseEntity<List<CounterDto>> getCounter() {
        return ResponseEntity.ok(counterService.getAll());
    }

    @PostMapping("/counters")
    public ResponseEntity<Counter> createCounter(@RequestBody CreateCounterRequest counter) {
        Counter newCounter = counterService.create(counter);
        return ResponseEntity.status(HttpStatus.CREATED).body(newCounter);
    }

    @PutMapping("counters/{id}")
    public ResponseEntity<Counter> updateCounter(@PathVariable Integer id,
                                                 @RequestBody CreateCounterRequest counter) {
        Counter updatedCounter = counterService.updateCounter(id, counter);
        return ResponseEntity.ok(updatedCounter);
    }

    //assign which services a counter handles.
    @PutMapping("counters/{id}/services")
    public ResponseEntity<HttpStatus> updateCounterServices(@PathVariable Integer id,
                                                        @RequestBody List<Integer> serviceIds) {
        counterService.updateCounterServices(id, serviceIds);
        return ResponseEntity.ok(HttpStatus.OK);
    }
//TODO : test counter endpoints then go to analytics

}
