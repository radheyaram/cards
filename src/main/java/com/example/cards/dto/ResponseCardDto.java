package com.example.cards.dto;

public record ResponseCardDto(
        String mobileNumber,
        String cardNumber,
        String cardType,
        int totalLimit,
        int amountUsed,
        int availableAmount) {
}
