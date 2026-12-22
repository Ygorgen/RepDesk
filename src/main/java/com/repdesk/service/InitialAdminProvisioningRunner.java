package com.repdesk.service;

import com.repdesk.config.TenantContext;
import com.repdesk.data.dto.v1.InitialAdminCredentials;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import java.io.Console;
import java.util.Arrays;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Component
@ConditionalOnProperty(name = "app.admin-provisioning.enabled", havingValue = "true")
public class InitialAdminProvisioningRunner implements ApplicationRunner {

    private static final Pattern TENANT_PATTERN = Pattern.compile("^[a-z0-9_]{2,32}$");

    private final InitialAdminProvisioningService provisioningService;
    private final Validator validator;
    private final String configuredTenant;

    public InitialAdminProvisioningRunner(
            InitialAdminProvisioningService provisioningService,
            Validator validator,
            @Value("${app.admin-provisioning.tenant:}") String configuredTenant
    ) {
        this.provisioningService = provisioningService;
        this.validator = validator;
        this.configuredTenant = configuredTenant;
    }

    @Override
    public void run(ApplicationArguments args) {
        String tenant = normalizeTenant(configuredTenant);
        Console console = System.console();
        if (console == null) {
            throw new IllegalStateException(
                    "Execute o provisionamento em um terminal interativo para ocultar a senha."
            );
        }

        console.printf("Provisionando o primeiro Admin do tenant %s.%n", tenant);
        String name = console.readLine("Nome: ");
        String email = console.readLine("E-mail: ");
        char[] password = console.readPassword("Senha (8 a 72 caracteres): ");
        char[] confirmation = console.readPassword("Confirme a senha: ");

        try {
            if (password == null || confirmation == null) {
                throw new IllegalStateException("Não foi possível ler a senha no terminal.");
            }
            if (!Arrays.equals(password, confirmation)) {
                throw new IllegalArgumentException("As senhas não coincidem.");
            }

            InitialAdminCredentials credentials = new InitialAdminCredentials(
                    name,
                    email,
                    new String(password)
            );
            validate(credentials);

            TenantContext.setTenant(tenant);
            try {
                provisioningService.createFirstAdmin(credentials);
            } finally {
                TenantContext.clear();
            }

            console.printf("Admin criado para o tenant %s. Você já pode iniciar a API normalmente.%n", tenant);
        } finally {
            if (password != null) Arrays.fill(password, '\0');
            if (confirmation != null) Arrays.fill(confirmation, '\0');
        }
    }

    private String normalizeTenant(String tenant) {
        String normalized = tenant.trim().toLowerCase(Locale.ROOT);
        if (!TENANT_PATTERN.matcher(normalized).matches()) {
            throw new IllegalArgumentException(
                    "Informe --app.admin-provisioning.tenant com um tenant válido (2 a 32 caracteres)."
            );
        }
        return normalized;
    }

    private void validate(InitialAdminCredentials credentials) {
        Set<ConstraintViolation<InitialAdminCredentials>> violations = validator.validate(credentials);
        if (!violations.isEmpty()) {
            String message = violations.stream()
                    .map(violation -> violation.getPropertyPath() + ": " + violation.getMessage())
                    .sorted()
                    .collect(Collectors.joining("; "));
            throw new IllegalArgumentException("Dados inválidos para o Admin: " + message);
        }
    }
}
