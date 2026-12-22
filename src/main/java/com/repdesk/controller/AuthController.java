package com.repdesk.controller;

import com.repdesk.data.dto.v1.AuthResponseDTO;
import com.repdesk.data.dto.v1.AuthUserDTO;
import com.repdesk.data.dto.v1.LoginRequest;
import com.repdesk.model.AppUser;
import com.repdesk.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@ConditionalOnProperty(
        name = "app.admin-provisioning.enabled",
        havingValue = "false",
        matchIfMissing = true
)
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public AuthResponseDTO login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }

    @GetMapping("/me")
    public AuthUserDTO currentUser(@AuthenticationPrincipal AppUser user) {
        return AuthUserDTO.from(user);
    }
}
