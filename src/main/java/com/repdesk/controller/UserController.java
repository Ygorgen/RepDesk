package com.repdesk.controller;

import com.repdesk.data.dto.v1.AuthUserDTO;
import com.repdesk.data.dto.v1.CreateUserRequest;
import com.repdesk.data.dto.v1.UpdateUserRequest;
import com.repdesk.data.dto.v1.UserActivationRequest;
import com.repdesk.model.AppUser;
import com.repdesk.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<AuthUserDTO> findAll() {
        return userService.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AuthUserDTO create(@Valid @RequestBody CreateUserRequest request) {
        return userService.create(request);
    }

    @PutMapping("/{id}")
    public AuthUserDTO update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateUserRequest request
    ) {
        return userService.update(id, request);
    }

    @PatchMapping("/{id}/activation")
    public AuthUserDTO updateActivation(
            @PathVariable Long id,
            @Valid @RequestBody UserActivationRequest request,
            @AuthenticationPrincipal AppUser currentUser
    ) {
        return userService.setEnabled(id, request.enabled(), currentUser.getId());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(
            @PathVariable Long id,
            @AuthenticationPrincipal AppUser currentUser
    ) {
        userService.delete(id, currentUser.getId());
    }
}
