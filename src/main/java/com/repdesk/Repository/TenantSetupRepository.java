package com.repdesk.Repository;

import com.repdesk.model.TenantSetup;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface TenantSetupRepository extends JpaRepository<TenantSetup, Integer> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT setup FROM TenantSetup setup WHERE setup.id = :id")
    Optional<TenantSetup> lockById(@Param("id") Integer id);
}
