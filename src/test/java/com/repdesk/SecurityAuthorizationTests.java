package com.repdesk;

import com.repdesk.data.dto.v1.MonthlyFinancialSummaryDTO;
import com.repdesk.data.dto.v1.ServiceOrderDTO;
import com.repdesk.enums.ServiceOrderStatus;
import com.repdesk.service.InternalServiceService;
import com.repdesk.service.ServiceOrderService;
import com.repdesk.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.RequestPostProcessor;

import java.math.BigDecimal;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.options;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;

@SpringBootTest(properties = "app.security.jwt-secret=test-secret-for-application-context-tests-32-bytes")
@AutoConfigureMockMvc
class SecurityAuthorizationTests {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private InternalServiceService internalServiceService;

    @MockitoBean
    private ServiceOrderService serviceOrderService;

    @MockitoBean
    private UserService userService;

    @Test
    @WithMockUser(roles = "ATTENDANT")
    void attendantCanAccessDailySummary() throws Exception {
        when(internalServiceService.getDailyFinancialSummary("21-12-2026"))
                .thenReturn(new MonthlyFinancialSummaryDTO(
                        BigDecimal.ZERO,
                        BigDecimal.ZERO,
                        BigDecimal.ZERO
                ));

        mockMvc.perform(get("/api/v1/internal-services/financial-summary/date")
                        .param("date", "21-12-2026")
                        .with(tenantHost()))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void adminCanAccessMonthlySummary() throws Exception {
        when(internalServiceService.getMonthlyFinancialSummary("12-2026"))
                .thenReturn(new MonthlyFinancialSummaryDTO(
                        BigDecimal.ZERO,
                        BigDecimal.ZERO,
                        BigDecimal.ZERO
                ));

        mockMvc.perform(get("/api/v1/internal-services/financial-summary/month")
                        .param("month", "12-2026")
                        .with(tenantHost()))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(roles = "ATTENDANT")
    void attendantCannotAccessMonthlySummary() throws Exception {
        mockMvc.perform(get("/api/v1/internal-services/financial-summary/month")
                        .param("month", "12-2026")
                        .with(tenantHost()))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(roles = "TECHNICIAN")
    void technicianCannotAccessInternalServices() throws Exception {
        mockMvc.perform(get("/api/v1/internal-services/date")
                        .param("date", "21-12-2026")
                        .with(tenantHost()))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(roles = "ATTENDANT")
    void onlyAdminsCanActivateOrDeleteUsers() throws Exception {
        mockMvc.perform(patch("/api/v1/users/2/activation")
                        .with(tenantHost())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"enabled\":true}"))
                .andExpect(status().isForbidden());

        mockMvc.perform(delete("/api/v1/users/2")
                        .with(tenantHost()))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(roles = "TECHNICIAN")
    void technicianCanOnlyUseStatusUpdateEndpoint() throws Exception {
        ServiceOrderDTO updatedOrder = new ServiceOrderDTO();
        updatedOrder.setProtocol("OS-TEST");
        updatedOrder.setStatus(ServiceOrderStatus.READY);
        when(serviceOrderService.updateOrderStatus("OS-TEST", ServiceOrderStatus.READY))
                .thenReturn(updatedOrder);

        mockMvc.perform(patch("/api/v1/service-orders/OS-TEST/status")
                        .with(tenantHost())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"status\":\"READY\"}"))
                .andExpect(status().isOk());

        verify(serviceOrderService).updateOrderStatus("OS-TEST", ServiceOrderStatus.READY);

        mockMvc.perform(put("/api/v1/service-orders")
                        .with(tenantHost())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(roles = "ATTENDANT")
    void serviceOrderRequiresDeviceModel() throws Exception {
        mockMvc.perform(post("/api/v1/service-orders")
                        .with(tenantHost())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"clientName\":\"Cliente\",\"deviceModel\":\" \"}"))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(serviceOrderService);
    }

    @Test
    void preflightAllowsConfiguredTenantFrontendOrigin() throws Exception {
        mockMvc.perform(options("/api/v1/auth/login")
                        .with(tenantHost())
                        .header("Origin", "http://kingcell.localhost:5173")
                        .header("Access-Control-Request-Method", "POST")
                        .header("Access-Control-Request-Headers", "authorization,content-type"))
                .andExpect(status().isOk())
                .andExpect(header().string(
                        "Access-Control-Allow-Origin",
                        "http://kingcell.localhost:5173"
                ));
    }

    @Test
    void preflightRejectsUnconfiguredOrigin() throws Exception {
        mockMvc.perform(options("/api/v1/auth/login")
                        .with(tenantHost())
                        .header("Origin", "https://untrusted.example")
                        .header("Access-Control-Request-Method", "POST"))
                .andExpect(status().isForbidden());
    }

    private static RequestPostProcessor tenantHost() {
        return request -> {
            request.setServerName("kingcell.localhost");
            return request;
        };
    }
}
