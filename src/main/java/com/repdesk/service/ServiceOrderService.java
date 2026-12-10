package com.repdesk.service;

import com.repdesk.Repository.ServiceOrderRepository;
import com.repdesk.controller.TestLogControler;
import com.repdesk.data.dto.v1.ServiceOrderDTO;
import com.repdesk.enums.ServiceOrderStatus;
import com.repdesk.exception.ResourceNotFoundException;
import com.repdesk.mapper.custom.ServiceOrderMapper;
import com.repdesk.model.ServiceOrder;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;

import static com.repdesk.mapper.ObjectMapper.*;

@Service
public class ServiceOrderService {
    private Logger logger = LoggerFactory.getLogger(TestLogControler.class.getName());

    @Autowired
    ServiceOrderRepository repository;

    @Autowired
    ServiceOrderMapper converter;

    @Transactional
    public ServiceOrderDTO createServiceOrder(ServiceOrderDTO dto) {
        logger.info("Creating a service order");

        var entity = parseObjetct(dto, ServiceOrder.class);

        entity.setProtocol(generateProtocol());
        entity.setStatus(ServiceOrderStatus.RECEIVED);
        entity.setDeviceReceivedOn(LocalDateTime.now());

        var savedEntity = repository.save(entity);

        return parseObjetct(savedEntity, ServiceOrderDTO.class);
    }

    public ServiceOrderDTO findServiceOrderById(Long id) {
        logger.info("Finding one service order");

        var entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Service order not found"));


        return parseObjetct(entity, ServiceOrderDTO.class);

    }

    public List<ServiceOrderDTO> findAllServices() {
        logger.info("Finding all service order");

        return parseListObjetct(repository.findAll(), ServiceOrderDTO.class);
    }

    public List<ServiceOrderDTO> findServiceOrdersByDate(LocalDate date) {
        logger.info("Finding service order per day");

        LocalDateTime start = date.atStartOfDay();
        LocalDateTime end = date.plusDays(1).atStartOfDay();


        return repository.findByDeviceReceivedOnGreaterThanEqualAndDeviceReceivedOnLessThan(start, end)
                .stream()
                .map(order -> parseObjetct(order, ServiceOrderDTO.class))
                .toList();
    }

    public List<ServiceOrderDTO> findServiceOrdersByMonth(YearMonth month) {
        logger.info("Finding service orders for month: {}", month);

        LocalDateTime start = month.atDay(1).atStartOfDay();
        LocalDateTime end = month.plusMonths(1).atDay(1).atStartOfDay();

        return repository.findByDeviceReceivedOnGreaterThanEqualAndDeviceReceivedOnLessThan(start, end)
                .stream()
                .map(order -> parseObjetct(order, ServiceOrderDTO.class))
                .toList();
    }

    private String generateProtocol() {
        String date = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("ddMMyyyy"));

        String protocol;

        do {
            String randomCode = UUID.randomUUID()
                    .toString()
                    .substring(0, 8)
                    .toUpperCase();
            protocol = "OS-" + date + "-" + randomCode;
        } while (repository.existsByProtocol(protocol));
        return protocol;
    }
}