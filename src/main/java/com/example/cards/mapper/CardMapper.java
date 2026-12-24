package com.example.cards.mapper;

import com.example.cards.dto.RequestCardDto;
import com.example.cards.dto.ResponseCardDto;
import com.example.cards.entity.Card;
import org.springframework.beans.BeanUtils;

public class CardMapper {

    private CardMapper() {
    }

    public static Card mapToEntity(RequestCardDto requestCardDto, Card card) {
        BeanUtils.copyProperties(requestCardDto, card);
        return card;
    }

    public static ResponseCardDto mapToResponseDto(Card card) {
        return new ResponseCardDto(
                card.getMobileNumber(),
                card.getCardNumber(),
                card.getCardType(),
                card.getTotalLimit(),
                card.getAmountUsed(),
                card.getAvailableAmount());
    }
}
