package com.repdesk.controller;

import com.repdesk.controller.docs.ServiceOrderControllerDocs;
import com.repdesk.data.dto.v1.ServiceOrderDTO;
import com.repdesk.enums.ServiceOrderStatus;
import com.repdesk.service.ServiceOrderService;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.YearMonth;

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
            @Valid @RequestBody ServiceOrderDTO serviceOrder) {
        ServiceOrderDTO created = service.createServiceOrder(serviceOrder);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping(value = "/all", produces = MediaType.APPLICATION_JSON_VALUE)
    @Override
    public ResponseEntity<Page<ServiceOrderDTO>> findAllServices(
            @RequestParam(value = "page", defaultValue = "0") Integer page,
            @RequestParam(value = "size", defaultValue = "5") Integer size,
            @RequestParam(value = "direction", defaultValue = "desc") String direction
    ) {
        var sortDirection = "asc".equalsIgnoreCase(direction) ? Sort.Direction.ASC : Sort.Direction.DESC;
        Sort sort = Sort.by(sortDirection, "deviceReceivedOn").and(Sort.by(sortDirection, "id"));
        Pageable pageable = PageRequest.of(page, size, sort);
        return ResponseEntity.ok(service.findAllServices(pageable));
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
    public ResponseEntity<Page<ServiceOrderDTO>> findOrderByDate(
            @Parameter(description = "Order date in dd-MM-yyyy format", example = "18-12-2026", required = true)
            @RequestParam
            @DateTimeFormat(pattern = "dd-MM-yyyy")
            LocalDate date,
            @RequestParam(value = "page", defaultValue = "0") Integer page,
            @RequestParam(value = "size", defaultValue = "5") Integer size,
            @RequestParam(value = "direction", defaultValue = "desc") String direction
    ) {
        var sortDirection = "asc".equalsIgnoreCase(direction) ? Sort.Direction.ASC : Sort.Direction.DESC;
        Sort sort = Sort.by(sortDirection, "deviceReceivedOn").and(Sort.by(sortDirection, "id"));
        Pageable pageable = PageRequest.of(page, size, sort);

        Page<ServiceOrderDTO> orders = service.findServiceOrdersByDate(date, pageable);
        if (orders.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(orders);
    }

    @GetMapping(value = "/month", produces = MediaType.APPLICATION_JSON_VALUE)
    @Override
    public ResponseEntity<Page<ServiceOrderDTO>> findOrderByMonth(
            @Parameter(description = "Month and year in MM-yyyy format", example = "12-2026", required = true)
            @RequestParam
            @DateTimeFormat(pattern = "MM-yyyy")
            YearMonth month,
            @RequestParam(value = "page", defaultValue = "0") Integer page,
            @RequestParam(value = "size", defaultValue = "5") Integer size,
            @RequestParam(value = "direction", defaultValue = "desc") String direction
    ) {
        var sortDirection = "asc".equalsIgnoreCase(direction) ? Sort.Direction.ASC : Sort.Direction.DESC;
        Sort sort = Sort.by(sortDirection, "deviceReceivedOn").and(Sort.by(sortDirection, "id"));
        Pageable pageable = PageRequest.of(page, size, sort);

        Page<ServiceOrderDTO> orders = service.findServiceOrdersByMonth(month, pageable);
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
            @Valid @RequestBody ServiceOrderDTO serviceOrder) {
        return ResponseEntity.ok(service.updateOrder(serviceOrder));
    }

    @PatchMapping(value = "/{protocol}/status", consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ServiceOrderDTO> updateStatus(
            @PathVariable String protocol,
            @Valid @RequestBody UpdateServiceOrderStatusRequest request) {
        return ResponseEntity.ok(service.updateOrderStatus(protocol, request.status()));
    }

    @GetMapping(value = "/status", produces = MediaType.APPLICATION_JSON_VALUE)
    @Override
    public ResponseEntity<Page<ServiceOrderDTO>> findByStatus(
            @RequestParam ServiceOrderStatus status,
            @RequestParam(value = "page", defaultValue = "0") Integer page,
            @RequestParam(value = "size", defaultValue = "5") Integer size,
            @RequestParam(value = "direction", defaultValue = "desc") String direction
    ) {
        var sortDirection = "asc".equalsIgnoreCase(direction)
                ? Sort.Direction.ASC
                : Sort.Direction.DESC;

        Sort sort = Sort.by(sortDirection, "deviceReceivedOn")
                .and(Sort.by(sortDirection, "id"));

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<ServiceOrderDTO> orders = service.findServiceOrdersByStatus(status, pageable);

        if (orders.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(orders);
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