package com.repdesk.controller;

import com.repdesk.data.dto.v1.PublicServiceOrderDTO;
import com.repdesk.service.ServiceOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/public/service-orders")
public class PublicServiceOrderController {

    @Autowired
    private ServiceOrderService service;

    @GetMapping(value = "/{protocol}", produces = MediaType.APPLICATION_JSON_VALUE)
    public PublicServiceOrderDTO findByProtocol(@PathVariable String protocol) {
        return service.findPublicByProtocol(protocol);
    }
}