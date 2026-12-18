package com.repdesk.service;

import com.repdesk.controller.TestLogControler;
import com.repdesk.data.dto.v1.InternalServiceDTO;
import com.repdesk.data.dto.v1.MonthlyFinancialSummaryDTO;
import com.repdesk.exception.ResourceNotFoundException;
import com.repdesk.mapper.custom.InternalServiceMapper;
import com.repdesk.Repository.InternalServiceRepository;
import com.repdesk.model.InternalService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.List;

import static com.repdesk.mapper.ObjectMapper.*;

@Service
public class InternalServiceService {
    private Logger logger = LoggerFactory.getLogger(TestLogControler.class.getName());

    @Autowired
    private InternalServiceRepository repository;

    @Autowired
    private InternalServiceMapper mapper;

    public InternalServiceDTO create(InternalServiceDTO dto) {
        logger.info("Creating a internal service");

        var entity = parseObjetct(dto, InternalService.class);

        entity.setCreatedAt(LocalDate.now());
        return parseObjetct(repository.save(entity), InternalServiceDTO.class);
    }

    public List<InternalServiceDTO> findByDate(String date) {
        logger.info("Finding internal services by date");

        LocalDate localDate = LocalDate.parse(
                date,
                DateTimeFormatter.ofPattern("dd-MM-yyyy")
        );

        return parseListObjetct(
                repository.findByCreatedAtBetween(localDate, localDate),
                InternalServiceDTO.class
        );
    }

    public List<InternalServiceDTO> findByMonth(String month) {
        logger.info("Finding internal services by month");

        YearMonth yearMonth = YearMonth.parse(
                month,
                DateTimeFormatter.ofPattern("MM-yyyy")
        );

        return parseListObjetct(
                repository.findByCreatedAtBetween(
                        yearMonth.atDay(1),
                        yearMonth.atEndOfMonth()
                ),
                InternalServiceDTO.class
        );
    }

    public InternalServiceDTO findByProtocol(String protocol) {
        logger.info("Finding internal service by protocol");

        var entity = repository.findByProtocol(protocol)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No internal service found for this protocol"
                ));

        return parseObjetct(entity, InternalServiceDTO.class);
    }

    public InternalServiceDTO updateInternalService(InternalServiceDTO dto) {
        logger.info("Updating internal service");

        InternalService entity = repository.findByProtocol(dto.getProtocol())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No internal service found for this protocol"
                ));

        mapper.updateEntityFromDTO(dto, entity);

        return parseObjetct(repository.save(entity), InternalServiceDTO.class);
    }
    public void deleteInternalService(String protocol) {
        logger.info("Deleting internal service");

        InternalService entity = repository.findByProtocol(protocol)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No internal service found for this protocol"
                ));

        repository.delete(entity);
    }

    @Transactional(readOnly = true)
    public MonthlyFinancialSummaryDTO getMonthlyFinancialSummary(String month) {

        YearMonth yearMonth = YearMonth.parse(
                month,
                DateTimeFormatter.ofPattern("MM-yyyy")
        );

        LocalDate start = yearMonth.atDay(1);
        LocalDate end = yearMonth.plusMonths(1).atDay(1);

        return repository.getMonthlyFinancialSummary(start, end);
    }

    @Transactional(readOnly = true)
    public MonthlyFinancialSummaryDTO getDailyFinancialSummary(String date) {

        LocalDate searchDate = LocalDate.parse(
                date,
                DateTimeFormatter.ofPattern("dd-MM-yyyy")
        );

        return repository.getDailyFinancialSummary(searchDate);
    }

}