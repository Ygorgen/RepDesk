package com.repdesk.enums;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum PaymentMethod {
    PIX,
    CREDIT,
    DEBIT,
    CASH;

    @JsonCreator
    public static PaymentMethod fromValue(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return PaymentMethod.valueOf(value.trim().toUpperCase());
    }
}