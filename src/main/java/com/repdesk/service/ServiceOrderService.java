package com.repdesk.service;

import com.repdesk.Repository.ServiceOrderRepository;
import com.repdesk.data.dto.v1.PublicServiceOrderDTO;
import com.repdesk.data.dto.v1.ServiceOrderDTO;
import com.repdesk.enums.ServiceOrderStatus;
import com.repdesk.exception.ResourceNotFoundException;
import com.repdesk.model.ServiceOrder;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

import static com.repdesk.mapper.ObjectMapper.*;

@Service
public class ServiceOrderService {

    private static final Logger logger = LoggerFactory.getLogger(ServiceOrderService.class);

    @Autowired
    private ServiceOrderRepository repository;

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

    public Page<ServiceOrderDTO> findServiceOrdersByDate(LocalDate date, Pageable pageable) {
        logger.info("Finding service order per day: {}", date);

        LocalDateTime start = date.atStartOfDay();
        LocalDateTime end = date.plusDays(1).atStartOfDay();

        return repository.findByDeviceReceivedOnGreaterThanEqualAndDeviceReceivedOnLessThan(start, end, pageable)
                .map(order -> parseObjetct(order, ServiceOrderDTO.class));
    }

    public Page<ServiceOrderDTO> findServiceOrdersByMonth(YearMonth month, Pageable pageable) {
        logger.info("Finding service orders for month: {}", month);

        LocalDateTime start = month.atDay(1).atStartOfDay();
        LocalDateTime end = month.plusMonths(1).atDay(1).atStartOfDay();

        return repository.findByDeviceReceivedOnGreaterThanEqualAndDeviceReceivedOnLessThan(start, end, pageable)
                .map(order -> parseObjetct(order, ServiceOrderDTO.class));
    }

    public ServiceOrderDTO findServiceOrderByProtocol(String protocol) {
        logger.info("Finding service order by protocol");

        var entity = repository.findByProtocol(protocol)
                .orElseThrow(() -> new ResourceNotFoundException("Service order not found"));

        return parseObjetct(entity, ServiceOrderDTO.class);
    }

    public ServiceOrderDTO updateOrder(ServiceOrderDTO serviceOrder) {
        logger.info("Updating a service order");

        ServiceOrder entity = repository.findByProtocol(serviceOrder.getProtocol())
                .orElseThrow(() -> new ResourceNotFoundException("No service order for this protocol"));

        entity.setClientName(serviceOrder.getClientName());
        entity.setDeviceModel(serviceOrder.getDeviceModel());
        entity.setContactNumber(serviceOrder.getContactNumber());
        entity.setStatus(serviceOrder.getStatus());
        entity.setProblem(serviceOrder.getProblem());
        entity.setTurnsOn(serviceOrder.getTurnsOn());
        entity.setScreenWorking(serviceOrder.getScreenWorking());
        entity.setChargingWorking(serviceOrder.getChargingWorking());
        entity.setTouchWorking(serviceOrder.getTouchWorking());
        entity.setPhysicalDamage(serviceOrder.getPhysicalDamage());
        entity.setWetDevice(serviceOrder.isWetDevice());
        entity.setObservations(serviceOrder.getObservations());
        entity.setBudgetAmount(serviceOrder.getBudgetAmount());
        entity.setPaymentMethod(serviceOrder.getPaymentMethod());
        entity.setPaymentAmount(serviceOrder.getPaymentAmount());
        entity.setSecondPaymentMethod(serviceOrder.getSecondPaymentMethod());
        entity.setSecondPaymentAmount(serviceOrder.getSecondPaymentAmount());
        entity.setDeviceReceivedOn(serviceOrder.getDeviceReceivedOn());
        entity.setEstimatedCompletionTime(serviceOrder.getEstimatedCompletionTime());
        entity.setDeliveredAt(serviceOrder.getDeliveredAt());

        return parseObjetct(repository.save(entity), ServiceOrderDTO.class);
    }

    public ServiceOrderDTO updateOrderStatus(String protocol, ServiceOrderStatus status) {
        ServiceOrder entity = repository.findByProtocol(protocol)
                .orElseThrow(() -> new ResourceNotFoundException("No service order for this protocol"));

        entity.setStatus(status);
        return parseObjetct(repository.save(entity), ServiceOrderDTO.class);
    }

    public void deleteOrder(String protocol) {
        logger.info("Deleting a service order");

        ServiceOrder entity = repository.findByProtocol(protocol)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No service order for this protocol"));

        repository.delete(entity);
    }

    public PublicServiceOrderDTO findPublicByProtocol(String protocol) {
        ServiceOrderDTO dto = findServiceOrderByProtocol(protocol);

        return parseObjetct(dto, PublicServiceOrderDTO.class);
    }

    public Page<ServiceOrderDTO> findAllServices(Pageable pageable) {
        logger.info("Finding all service orders");

        return repository.findAll(pageable)
                .map(order -> parseObjetct(order, ServiceOrderDTO.class));
    }

    public Page<ServiceOrderDTO> findServiceOrdersByStatus(
            ServiceOrderStatus status,
            Pageable pageable) {

        logger.info("Finding service orders by status: {}", status);

        return repository.findByStatus(status, pageable)
                .map(order -> parseObjetct(order, ServiceOrderDTO.class));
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