package com.banking.app.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record AccountDto(
    Long accountId,

    @NotBlank(message = "Account number cannot be blank")
    String accountNumber,

    @NotBlank(message = "Account holder name cannot be blank")
    String accountHolderName,

    @NotBlank(message = "Account type cannot be blank")
    @Pattern(regexp = "SAVINGS|CHECKING|BUSINESS", message = "Account type must be SAVINGS, CHECKING, or BUSINESS")
    String accountType,

    @NotNull(message = "Balance cannot be null")
    @DecimalMin(value = "0.0", inclusive = false, message = "Balance must be greater than 0")
    BigDecimal balance,

    @NotBlank(message = "Email cannot be blank")
    @Email(message = "Email should be valid")
    String email,

    @NotBlank(message = "Phone number cannot be blank")
    @Pattern(regexp = "^[0-9]{10}$", message = "Phone number must be 10 digits")
    String phoneNumber,

    LocalDateTime createdAt,
    LocalDateTime updatedAt,
    Boolean isActive
) {
}



