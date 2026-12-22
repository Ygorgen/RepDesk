package com.repdesk.data.dto.v1;

import jakarta.validation.constraints.NotNull;

public record UserActivationRequest(@NotNull Boolean enabled) {
}
