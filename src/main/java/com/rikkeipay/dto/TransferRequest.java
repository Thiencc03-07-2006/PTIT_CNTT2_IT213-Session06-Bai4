package com.rikkeipay.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import org.springframework.ai.tool.annotation.ToolParam;

import java.math.BigDecimal;

public record TransferRequest(

        @NotBlank(message = "Sender account ID must not be blank")
        @ToolParam(description = "ID of the source bank account belonging to the currently authenticated user")
        String senderAccountId,

        @NotBlank(message = "Receiver account number must not be blank")
        @Size(min = 6, max = 20,
                message = "Receiver account number must contain 6-20 characters")
        @ToolParam(description = "Bank account number of the recipient")
        String receiverAccountNumber,

        @NotBlank(message = "Bank code must not be blank")
        @Pattern(
                regexp = "VCB|TCB|MB",
                message = "Bank code must be one of: VCB, TCB, MB"
        )
        @ToolParam(description = "Recipient bank code. Supported banks: VCB, TCB, MB")
        String bankCode,

        @NotNull(message = "Amount must not be null")
        @DecimalMin(
                value = "10000.00",
                inclusive = false,
                message = "Amount must be greater than 10,000 VND"
        )
        @ToolParam(description = "Transfer amount in Vietnamese Dong (VND). Must be greater than 10,000 VND")
        BigDecimal amount,

        @Size(max = 255,
                message = "Description must not exceed 255 characters")
        @ToolParam(description = "Optional transfer description")
        String description
) {
}