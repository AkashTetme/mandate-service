package com.bfsi.mandate_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record MandateRequest(

        @NotBlank(message = "Customer ID is required")
        @Size(max = 30, message = "Customer ID must not exceed 30 characters")
        String customerId,

        @NotBlank(message = "Account number is required")
        @Size(max = 34, message = "Account number must not exceed 34 characters")
        String accountNumber,

        @NotNull(message = "Amount is required")
        @Positive(message = "Amount must be greater than zero")
        BigDecimal amount,

        @NotBlank(message = "Frequency is required")
        String frequency

) {
}
