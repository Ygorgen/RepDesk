package com.repdesk;

import com.repdesk.Repository.AppUserRepository;
import com.repdesk.Repository.TenantSetupRepository;
import com.repdesk.data.dto.v1.InitialAdminCredentials;
import com.repdesk.enums.UserRole;
import com.repdesk.model.AppUser;
import com.repdesk.model.TenantSetup;
import com.repdesk.service.InitialAdminProvisioningService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class InitialAdminProvisioningServiceTest {

    @Mock
    private AppUserRepository userRepository;

    @Mock
    private TenantSetupRepository tenantSetupRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private InitialAdminProvisioningService service;

    @Test
    void createsOnlyAnAdminAndMarksTenantProvisioned() {
        TenantSetup setup = org.mockito.Mockito.mock(TenantSetup.class);
        when(tenantSetupRepository.lockById(1)).thenReturn(Optional.of(setup));
        when(setup.isBootstrapCompleted()).thenReturn(false);
        when(userRepository.count()).thenReturn(0L);
        when(passwordEncoder.encode("strong-password")).thenReturn("encoded-password");

        service.createFirstAdmin(
                new InitialAdminCredentials("  Ygor  ", " YGOR@example.com ", "strong-password")
        );

        ArgumentCaptor<AppUser> adminCaptor = ArgumentCaptor.forClass(AppUser.class);
        verify(userRepository).save(adminCaptor.capture());
        AppUser admin = adminCaptor.getValue();
        assertEquals("Ygor", admin.getName());
        assertEquals("ygor@example.com", admin.getUsername());
        assertEquals("encoded-password", admin.getPassword());
        assertEquals(UserRole.ADMIN, admin.getRole());
        verify(setup).setBootstrapCompleted(true);
        verify(tenantSetupRepository).save(setup);
    }

    @Test
    void refusesProvisioningIfTenantAlreadyHasAUser() {
        TenantSetup setup = org.mockito.Mockito.mock(TenantSetup.class);
        when(tenantSetupRepository.lockById(1)).thenReturn(Optional.of(setup));
        when(setup.isBootstrapCompleted()).thenReturn(false);
        when(userRepository.count()).thenReturn(1L);

        assertThrows(
                IllegalStateException.class,
                () -> service.createFirstAdmin(
                        new InitialAdminCredentials("Ygor", "ygor@example.com", "strong-password")
                )
        );
    }
}
