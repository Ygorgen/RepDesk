package com.repdesk.Repository;

import com.repdesk.model.ServiceOrder;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface ServiceOrderRepository extends JpaRepository<ServiceOrder,Long> {

    boolean existsByProtocol(String protocol);

    List<ServiceOrder> findByDeviceReceivedOnGreaterThanEqualAndDeviceReceivedOnLessThan(
            LocalDateTime start,
            LocalDateTime end
    );

    Optional<ServiceOrder> findByProtocol(String protocol);

}
