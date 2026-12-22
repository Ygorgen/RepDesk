package com.repdesk.service;

import com.repdesk.Repository.AppUserRepository;
import com.repdesk.data.dto.v1.AuthUserDTO;
import com.repdesk.data.dto.v1.CreateUserRequest;
import com.repdesk.data.dto.v1.UpdateUserRequest;
import com.repdesk.enums.UserRole;
import com.repdesk.exception.ResourceNotFoundException;
import com.repdesk.model.AppUser;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Locale;

@Service
public class UserService {

    private final AppUserRepository repository;
    private final PasswordEncoder passwordEncoder;

    public UserService(AppUserRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional(readOnly = true)
    public List<AuthUserDTO> findAll() {
        return repository.findAllByOrderByNameAsc().stream()
                .map(AuthUserDTO::from)
                .toList();
    }

    @Transactional
    public AuthUserDTO create(CreateUserRequest request) {
        String email = normalizeEmail(request.email());
        if (repository.existsByEmailIgnoreCase(email)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Já existe um usuário com esse e-mail.");
        }

        AppUser user = new AppUser(
                request.name().trim(),
                email,
                passwordEncoder.encode(request.password()),
                request.role()
        );
        return AuthUserDTO.from(repository.save(user));
    }

    @Transactional
    public AuthUserDTO update(Long id, UpdateUserRequest request) {
        AppUser user = findUser(id);
        if (user.isEnabled() && user.getRole() == UserRole.ADMIN
                && request.role() != UserRole.ADMIN) {
            ensureAnotherActiveAdminExists();
        }
        String email = normalizeEmail(request.email());
        if (repository.existsByEmailIgnoreCaseAndIdNot(email, id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Já existe um usuário com esse e-mail.");
        }

        user.setName(request.name().trim());
        user.setEmail(email);
        user.setRole(request.role());
        if (request.password() != null && !request.password().isBlank()) {
            user.setPasswordHash(passwordEncoder.encode(request.password()));
        }
        return AuthUserDTO.from(repository.save(user));
    }

    @Transactional
    public AuthUserDTO setEnabled(Long id, boolean enabled, Long currentUserId) {
        if (id.equals(currentUserId)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Não é permitido alterar a situação da própria conta."
            );
        }

        AppUser user = findUser(id);
        if (!enabled && user.isEnabled() && user.getRole() == UserRole.ADMIN) {
            ensureAnotherActiveAdminExists();
        }
        user.setEnabled(enabled);
        return AuthUserDTO.from(repository.save(user));
    }

    @Transactional
    public void delete(Long id, Long currentUserId) {
        if (id.equals(currentUserId)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Não é permitido excluir a própria conta."
            );
        }

        AppUser user = findUser(id);
        if (user.isEnabled() && user.getRole() == UserRole.ADMIN) {
            ensureAnotherActiveAdminExists();
        }
        repository.delete(user);
    }

    private void ensureAnotherActiveAdminExists() {
        List<AppUser> activeAdmins =
                repository.findActiveUsersByRoleForUpdate(UserRole.ADMIN);
        if (activeAdmins.size() <= 1) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Não é permitido remover ou desativar o último Admin ativo."
            );
        }
    }

    private AppUser findUser(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }

    private String normalizeEmail(String email) {
        return email.trim().toLowerCase(Locale.ROOT);
    }
}
