package com.example.cards.service.impl;

import com.example.cards.common.constant.CardsConstants;
import com.example.cards.common.exception.custom.CardAlreadyExistsException;
import com.example.cards.common.exception.custom.CardNotFoundException;
import com.example.cards.dto.RequestCardDto;
import com.example.cards.dto.ResponseCardDto;
import com.example.cards.entity.Card;
import com.example.cards.mapper.CardMapper;
import com.example.cards.repository.CardRepository;
import com.example.cards.service.ICardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Random;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CardServiceImpl implements ICardService {

    private final CardRepository cardRepository;

    @Override
    @Transactional
    public void createCard(String mobileNumber) {
        if (cardRepository.existsByMobileNumber(mobileNumber)) {
            throw new CardAlreadyExistsException("Card already exists with mobile number: " + mobileNumber);
        }
        cardRepository.save(createNewCard(mobileNumber));
    }

    @Override
    public ResponseCardDto fetchCardDetails(String mobileNumber) {
        Card card = cardRepository.findByMobileNumber(mobileNumber)
                .orElseThrow(() -> new CardNotFoundException(
                        "Card does not exist with mobile number: " + mobileNumber));
        return CardMapper.mapToResponseDto(card);
    }

    @Override
    @Transactional
    public boolean updateCard(RequestCardDto requestCardDto) {
        Card existingCard = cardRepository.findByCardNumber(requestCardDto.cardNumber())
                .orElseThrow(() -> new CardNotFoundException(
                        "Card does not exist with card number: " + requestCardDto.cardNumber()));
        Card updatedCard = CardMapper.mapToEntity(requestCardDto, existingCard);
        Card savedCard = cardRepository.save(updatedCard);
        return savedCard.getCardId() != null;
    }

    @Override
    @Transactional
    public boolean deleteCard(String mobileNumber) {
        Card card = cardRepository.findByMobileNumber(mobileNumber)
                .orElseThrow(() -> new CardNotFoundException(
                        "Card does not exist with mobile number: " + mobileNumber));
        cardRepository.delete(card);
        return true;
    }

    private Card createNewCard(String mobileNumber) {
        Card card = new Card();
        String cardNumber = String.valueOf(
                1_000_000_000_000_000L + new Random().nextLong(9_000_000_000_000_000L));
        card.setCardNumber(cardNumber);
        card.setMobileNumber(mobileNumber);
        card.setCardType(CardsConstants.CREDIT_CARD);
        card.setTotalLimit(CardsConstants.NEW_CARD_LIMIT);
        card.setAmountUsed(0);
        card.setAvailableAmount(CardsConstants.NEW_CARD_LIMIT);
        return card;
    }
}
