package com.repdesk.service;

import com.repdesk.Repository.AppUserRepository;
import com.repdesk.Repository.TenantSetupRepository;
import com.repdesk.data.dto.v1.InitialAdminCredentials;
import com.repdesk.enums.UserRole;
import com.repdesk.model.AppUser;
import com.repdesk.model.TenantSetup;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Locale;

@Service
public class InitialAdminProvisioningService {

    private final AppUserRepository userRepository;
    private final TenantSetupRepository tenantSetupRepository;
    private final PasswordEncoder passwordEncoder;

    public InitialAdminProvisioningService(
            AppUserRepository userRepository,
            TenantSetupRepository tenantSetupRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.userRepository = userRepository;
        this.tenantSetupRepository = tenantSetupRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public void createFirstAdmin(InitialAdminCredentials credentials) {
        TenantSetup setup = tenantSetupRepository.lockById(1)
                .orElseThrow(() -> new IllegalStateException(
                        "Registro de configuração do tenant não encontrado. Verifique a migração Flyway."
                ));
        if (setup.isBootstrapCompleted() || userRepository.count() > 0) {
            throw new IllegalStateException(
                    "Este tenant já possui usuários; o primeiro Admin não pode ser criado novamente."
            );
        }

        AppUser admin = new AppUser(
                credentials.name().trim(),
                credentials.email().trim().toLowerCase(Locale.ROOT),
                passwordEncoder.encode(credentials.password()),
                UserRole.ADMIN
        );
        userRepository.save(admin);
        setup.setBootstrapCompleted(true);
        tenantSetupRepository.save(setup);
    }
}
