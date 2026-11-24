package com.repdesk.controller;

import com.repdesk.data.dto.v1.ServiceOrderDTO;
import com.repdesk.service.ServiceOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/service-orders")
public class ServiceOrderController {

    @Autowired
    private ServiceOrderService service;

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE,consumes = MediaType.APPLICATION_JSON_VALUE)
    public ServiceOrderDTO create(@RequestBody ServiceOrderDTO serviceOrder) {

        return service.createServiceOrder(serviceOrder);

    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ServiceOrderDTO findById(@PathVariable("id") Long id){

        return service.findServiceOrderById(id);
    }

}
