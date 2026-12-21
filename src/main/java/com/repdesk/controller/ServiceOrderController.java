package com.repdesk.controller;

import com.repdesk.controller.docs.ServiceOrderControllerDocs;
import com.repdesk.data.dto.v1.ServiceOrderDTO;
import com.repdesk.service.ServiceOrderService;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

@RestController
@RequestMapping("/api/v1/service-orders")
@Tag(name = "Service Order", description = "Endpoints for mapping service orders")
public class ServiceOrderController implements ServiceOrderControllerDocs {

    @Autowired
    private ServiceOrderService service;

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    @Override
    public ResponseEntity<ServiceOrderDTO> create(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Service order payload to create",
                    required = true,
                    content = @Content(schema = @Schema(implementation = ServiceOrderDTO.class))
            )
            @RequestBody ServiceOrderDTO serviceOrder) {
        ServiceOrderDTO created = service.createServiceOrder(serviceOrder);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping(value = "/all", produces = MediaType.APPLICATION_JSON_VALUE)
    @Override
    public ResponseEntity<List<ServiceOrderDTO>> findAllServices() {
        List<ServiceOrderDTO> services = service.findAllServices();
        if (services.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(services);
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Override
    public ResponseEntity<ServiceOrderDTO> findById(
            @Parameter(description = "Service order ID", example = "1", required = true)
            @PathVariable("id") Long id) {
        return ResponseEntity.ok(service.findServiceOrderById(id));
    }

    @GetMapping(value = "/date", produces = MediaType.APPLICATION_JSON_VALUE)
    @Override
    public ResponseEntity<List<ServiceOrderDTO>> findOrderByDate(
            @Parameter(description = "Order date in dd-MM-yyyy format", example = "18-12-2026", required = true)
            @RequestParam
            @DateTimeFormat(pattern = "dd-MM-yyyy")
            LocalDate date) {
        List<ServiceOrderDTO> orders = service.findServiceOrdersByDate(date);
        if (orders.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(orders);
    }

    @GetMapping(value = "/month", produces = MediaType.APPLICATION_JSON_VALUE)
    @Override
    public ResponseEntity<List<ServiceOrderDTO>> findOrderByMonth(
            @Parameter(description = "Month and year in MM-yyyy format", example = "12-2026", required = true)
            @RequestParam
            @DateTimeFormat(pattern = "MM-yyyy")
            YearMonth month) {
        List<ServiceOrderDTO> orders = service.findServiceOrdersByMonth(month);
        if (orders.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(orders);
    }

    @GetMapping(value = "/protocol/{protocol}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Override
    public ResponseEntity<ServiceOrderDTO> findByProtocol(
            @Parameter(description = "Protocol identifier", example = "OS-2026-0001", required = true)
            @PathVariable String protocol) {
        return ResponseEntity.ok(service.findServiceOrderByProtocol(protocol));
    }

    @PutMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @Override
    public ResponseEntity<ServiceOrderDTO> updateOrder(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Updated service order payload",
                    required = true,
                    content = @Content(schema = @Schema(implementation = ServiceOrderDTO.class))
            )
            @RequestBody ServiceOrderDTO serviceOrder) {
        return ResponseEntity.ok(service.updateOrder(serviceOrder));
    }

    @DeleteMapping("/{protocol}")
    @Override
    public ResponseEntity<Void> deleteOrder(
            @Parameter(description = "Protocol identifier", example = "OS-2026-0001", required = true)
            @PathVariable String protocol) {
        service.deleteOrder(protocol);
        return ResponseEntity.noContent().build();
    }
}