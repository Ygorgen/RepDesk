package com.repdesk.config;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.annotation.Order;
import org.springframework.core.Ordered;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
public class TenantFilter implements Filter {

    private static final Pattern VALID_TENANT_PATTERN = Pattern.compile("^[a-z0-9_]{2,32}$");
    private static final Set<String> RESERVED_SUBDOMAINS = Set.of("www", "localhost", "api", "admin");

    private final boolean allowHeaderOverride;

    public TenantFilter(
            @Value("${app.multitenancy.allow-header-override:false}") boolean allowHeaderOverride) {
        this.allowHeaderOverride = allowHeaderOverride;
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        String rawTenant = resolveRawTenant(req);

        if (rawTenant == null || rawTenant.isBlank() || "default".equals(rawTenant)) {
            writeError(res, HttpServletResponse.SC_BAD_REQUEST, "Nenhuma loja identificada na requisicao.");
            return;
        }

        String normalizedTenant = rawTenant.trim().toLowerCase(Locale.ROOT);
        if (!VALID_TENANT_PATTERN.matcher(normalizedTenant).matches()) {
            writeError(res, HttpServletResponse.SC_BAD_REQUEST, "Identificador de loja invalido.");
            return;
        }

        try {
            TenantContext.setTenant(normalizedTenant);
            chain.doFilter(request, response);
        } finally {
            TenantContext.clear();
        }
    }

    private String resolveRawTenant(HttpServletRequest req) {
        String tenantId = "default";

        String host = req.getServerName();
        if (host != null && host.contains(".")) {
            String sub = host.split("\\.")[0].toLowerCase(Locale.ROOT);
            if (!RESERVED_SUBDOMAINS.contains(sub)) {
                tenantId = sub;
            }
        }

        if (allowHeaderOverride) {
            String headerTenant = req.getHeader("X-Tenant-ID");
            if (headerTenant != null && !headerTenant.isBlank()) {
                tenantId = headerTenant;
            }
        }

        return tenantId;
    }

    private void writeError(HttpServletResponse res, int status, String message) throws IOException {
        res.setStatus(status);
        res.setContentType(MediaType.APPLICATION_JSON_VALUE);
        res.setCharacterEncoding("UTF-8");
        res.getWriter().write("{\"error\":\"" + message + "\"}");
    }
}