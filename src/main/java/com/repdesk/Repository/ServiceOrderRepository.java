package com.repdesk.Repository;

import com.repdesk.enums.ServiceOrderStatus;
import com.repdesk.model.ServiceOrder;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface ServiceOrderRepository extends JpaRepository<ServiceOrder, Long> {

    Optional<ServiceOrder> findByProtocol(String protocol);

    boolean existsByProtocol(String protocol);

    List<ServiceOrder> findByDeviceReceivedOnGreaterThanEqualAndDeviceReceivedOnLessThan(
            LocalDateTime start,
            LocalDateTime end
    );

    Page<ServiceOrder> findByStatus(ServiceOrderStatus status, Pageable pageable);

    Page<ServiceOrder> findByDeviceReceivedOnGreaterThanEqualAndDeviceReceivedOnLessThan(
            LocalDateTime start,
            LocalDateTime end,
            Pageable pageable
    );
}