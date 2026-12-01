package com.bfsi.mandate_service.dto;

import java.math.BigDecimal;
import java.time.Instant;

public record MandateResponse(

        String mandateId,
        String customerId,
        BigDecimal amount,
        String frequency,
        String status,
        Instant createdAt
) {
}
