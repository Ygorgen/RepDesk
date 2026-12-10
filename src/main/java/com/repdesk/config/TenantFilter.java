package com.repdesk.config;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import java.io.IOException;

@Component
@Order(1)
public class TenantFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        String host = req.getServerName(); // Ex: "https://seusistema.com.br" ou "alpha.localhost"

        String tenantId = "default";
        if (host != null && host.contains(".")) {
            String sub = host.split("\\.")[0];
            if (!sub.equals("www") && !sub.equals("localhost")) {
                tenantId = sub;
            }
        }

        // Opcional: permite testar via header no Postman (X-Tenant-ID)
        String headerTenant = req.getHeader("X-Tenant-ID");
        if (headerTenant != null && !headerTenant.isBlank()) {
            tenantId = headerTenant;
        }

        try {
            TenantContext.setTenant(tenantId);
            chain.doFilter(request, response);
        } finally {
            TenantContext.clear(); // Fundamental para não vazar dados entre requisições!
        }
    }
}