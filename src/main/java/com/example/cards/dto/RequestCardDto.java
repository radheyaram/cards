package com.example.cards.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public record RequestCardDto(
        @NotBlank(message = "Mobile number is required")
        @Pattern(regexp = "^[0-9]{10}$", message = "Mobile number must be 10 digits")
        String mobileNumber,

        @NotBlank(message = "Card number is required")
        @Pattern(regexp = "^[0-9]{16}$", message = "Card number must be 16 digits")
        String cardNumber,

        @NotBlank(message = "Card type cannot be null or empty")
        String cardType,

        @Positive(message = "Total card limit must be a positive value")
        int totalLimit,

        @PositiveOrZero(message = "Amount used must be equal to or greater than zero")
        int amountUsed,

        @PositiveOrZero(message = "Available amount must be equal to or greater than zero")
        int availableAmount) {
}
