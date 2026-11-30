package com.repdesk.exception;

import java.util.Date;

public record ExceptionResponse(Date Timestamp, String message, String details) {
}
