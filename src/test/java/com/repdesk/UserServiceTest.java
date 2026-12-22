package com.repdesk;

import com.repdesk.Repository.AppUserRepository;
import com.repdesk.data.dto.v1.AuthUserDTO;
import com.repdesk.enums.UserRole;
import com.repdesk.model.AppUser;
import com.repdesk.service.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private AppUserRepository repository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService service;

    @Test
    void reactivatesDisabledUser() {
        AppUser user = new AppUser("Atendente", "atendente@example.com", "hash", UserRole.ATTENDANT);
        ReflectionTestUtils.setField(user, "id", 2L);
        user.setEnabled(false);
        when(repository.findById(2L)).thenReturn(Optional.of(user));
        when(repository.save(user)).thenReturn(user);

        AuthUserDTO updated = service.setEnabled(2L, true, 1L);

        assertTrue(user.isEnabled());
        assertTrue(updated.enabled());
        verify(repository).save(user);
    }

    @Test
    void permanentlyDeletesUserAndPreventsDeletingOwnAccount() {
        AppUser user = new AppUser("Atendente", "atendente@example.com", "hash", UserRole.ATTENDANT);
        when(repository.findById(2L)).thenReturn(Optional.of(user));

        service.delete(2L, 1L);

        verify(repository).delete(user);
        assertEquals(
                HttpStatus.CONFLICT,
                assertThrows(ResponseStatusException.class, () -> service.delete(1L, 1L))
                        .getStatusCode()
        );
    }

    @Test
    void preventsRemovingLastActiveAdmin() {
        AppUser admin = new AppUser("Admin", "admin@example.com", "hash", UserRole.ADMIN);
        when(repository.findById(2L)).thenReturn(Optional.of(admin));
        when(repository.findActiveUsersByRoleForUpdate(UserRole.ADMIN)).thenReturn(List.of(admin));

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> service.delete(2L, 1L)
        );

        assertEquals(HttpStatus.CONFLICT, exception.getStatusCode());
        assertTrue(admin.isEnabled());
        verify(repository, never()).delete(admin);
        verify(repository, never()).save(admin);
    }

    @Test
    void preventsDeactivatingLastActiveAdmin() {
        AppUser admin = new AppUser("Admin", "admin@example.com", "hash", UserRole.ADMIN);
        when(repository.findById(2L)).thenReturn(Optional.of(admin));
        when(repository.findActiveUsersByRoleForUpdate(UserRole.ADMIN)).thenReturn(List.of(admin));

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> service.setEnabled(2L, false, 1L)
        );

        assertEquals(HttpStatus.CONFLICT, exception.getStatusCode());
        assertTrue(admin.isEnabled());
        verify(repository, never()).save(admin);
    }
}
