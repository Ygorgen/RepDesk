package com.repdesk.controller;

import com.repdesk.data.dto.v1.ServiceOrderDTO;
import com.repdesk.service.ServiceOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;


@RestController
@RequestMapping("/api/service-orders")
public class ServiceOrderController {

    @Autowired
    private ServiceOrderService service;

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ServiceOrderDTO create(@RequestBody ServiceOrderDTO serviceOrder) {

        return service.createServiceOrder(serviceOrder);

    }

    @GetMapping
    public ResponseEntity<List<ServiceOrderDTO>> findAllServices() {
        List<ServiceOrderDTO> services = service.findAllServices();
        return ResponseEntity.ok(services);
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ServiceOrderDTO findById(@PathVariable("id") Long id) {

        return service.findServiceOrderById(id);
    }

    @GetMapping(value = "/date", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<ServiceOrderDTO> findOrderByDate(
            @RequestParam
            @DateTimeFormat(pattern = "dd-MM-yyyy")
            LocalDate date) {

        return service.findServiceOrdersByDate(date);
    }

    @GetMapping(value = "/month", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<ServiceOrderDTO>> findOrderByMonth(
            @RequestParam
            @DateTimeFormat(pattern = "MM-yyyy")
            YearMonth month) {

        return ResponseEntity.ok(service.findServiceOrdersByMonth(month));
    }

}
