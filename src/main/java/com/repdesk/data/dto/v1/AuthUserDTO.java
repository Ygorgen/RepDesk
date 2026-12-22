package com.repdesk.data.dto.v1;

import com.repdesk.config.TenantContext;
import com.repdesk.model.AppUser;

import java.util.List;

public record AuthUserDTO(
        String id,
        String name,
        String email,
        String tenantName,
        boolean enabled,
        List<String> roles
) {
    public static AuthUserDTO from(AppUser user) {
        return new AuthUserDTO(
                user.getId().toString(),
                user.getName(),
                user.getUsername(),
                TenantContext.getTenant(),
                user.isEnabled(),
                List.of(user.getRole().name())
        );
    }
}
