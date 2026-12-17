package com.repdesk.Repository;

import com.repdesk.data.dto.v1.MonthlyFinancialSummaryDTO;
import com.repdesk.model.InternalService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Optional;

public interface InternalServiceRepository extends JpaRepository<InternalService, Long> {

    List<InternalService> findByCreatedAtBetween(
            LocalDate start,
            LocalDate end
    );

    Optional<InternalService> findByProtocol(String protocol);

    @Query("""
    SELECT new com.repdesk.data.dto.v1.MonthlyFinancialSummaryDTO(
        COALESCE(SUM(i.cost), 0),
        COALESCE(SUM(i.amountCharged), 0),
        COALESCE(SUM(i.amountCharged - i.cost), 0)
    )
    FROM InternalService i
    WHERE i.createdAt >= :start
      AND i.createdAt < :end
""")
    MonthlyFinancialSummaryDTO getMonthlyFinancialSummary(
            @Param("start") LocalDate start,
            @Param("end") LocalDate end
    );

    @Query("""
    SELECT new com.repdesk.data.dto.v1.MonthlyFinancialSummaryDTO(
        COALESCE(SUM(i.cost), 0),
        COALESCE(SUM(i.amountCharged), 0),
        COALESCE(SUM(i.amountCharged - i.cost), 0)
    )
    FROM InternalService i
    WHERE i.createdAt = :date
""")
    MonthlyFinancialSummaryDTO getDailyFinancialSummary(
            @Param("date") LocalDate date
    );
}
