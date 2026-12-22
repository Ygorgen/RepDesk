package com.repdesk.controller;

import com.repdesk.enums.ServiceOrderStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateServiceOrderStatusRequest(@NotNull ServiceOrderStatus status) {
}
