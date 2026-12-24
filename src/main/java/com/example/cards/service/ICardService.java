package com.example.cards.service;

import com.example.cards.dto.RequestCardDto;
import com.example.cards.dto.ResponseCardDto;

public interface ICardService {

    void createCard(String mobileNumber);

    ResponseCardDto fetchCardDetails(String mobileNumber);

    boolean updateCard(RequestCardDto requestCardDto);

    boolean deleteCard(String mobileNumber);
}
