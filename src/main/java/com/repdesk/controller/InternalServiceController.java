
package com.repdesk.controller;

import com.repdesk.data.dto.v1.InternalServiceDTO;
import com.repdesk.data.dto.v1.MonthlyFinancialSummaryDTO;
import com.repdesk.service.InternalServiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/internal-services")
public class InternalServiceController {

    @Autowired
    private InternalServiceService service;

    @PostMapping(
            produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE
    )
    public InternalServiceDTO create(@RequestBody InternalServiceDTO dto) {
        return service.create(dto);
    }

    @GetMapping(value = "/date", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<InternalServiceDTO> findByDate(@RequestParam String date) {
        return service.findByDate(date);
    }

    @GetMapping(value = "/month", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<InternalServiceDTO> findByMonth(@RequestParam String month) {
        return service.findByMonth(month);
    }

    @GetMapping(value = "/protocol/{protocol}", produces = MediaType.APPLICATION_JSON_VALUE)
    public InternalServiceDTO findByProtocol(@PathVariable String protocol) {
        return service.findByProtocol(protocol);
    }

    @PutMapping(
            value = "/update",
            produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE
    )
    public InternalServiceDTO update(@RequestBody InternalServiceDTO dto) {
        return service.updateInternalService(dto);
    }

    @DeleteMapping(value = "/{protocol}")
    public ResponseEntity<Void> delete(@PathVariable String protocol) {
        service.deleteInternalService(protocol);
        return ResponseEntity.noContent().build();
    }

    @GetMapping(
            value = "/financial-summary/month",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public MonthlyFinancialSummaryDTO getMonthlyFinancialSummary(
            @RequestParam String month) {

        return service.getMonthlyFinancialSummary(month);
    }

    @GetMapping(value = "/financial-summary/date", produces = MediaType.APPLICATION_JSON_VALUE)
    public MonthlyFinancialSummaryDTO getDailyFinancialSummary(
            @RequestParam String date) {

        return service.getDailyFinancialSummary(date);
    }
}
