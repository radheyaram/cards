package com.example.cards.controller;

import com.example.cards.common.constant.CardsConstants;
import com.example.cards.common.dto.CardsContactInfoDto;
import com.example.cards.common.dto.ResponseDto;
import com.example.cards.dto.RequestCardDto;
import com.example.cards.dto.ResponseCardDto;
import com.example.cards.service.ICardService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/cards")
@RequiredArgsConstructor
@RefreshScope
public class CardController {

    private final ICardService cardService;
    private final Environment environment;
    @Value("${build.version}")
    private String imageVersion;
    private final CardsContactInfoDto CardsContactInfoDto;

    @PostMapping("/create")
    public ResponseEntity<ResponseDto> createCard(@Valid @RequestParam
                                                  @NotBlank(message = "Mobile number is required")
                                                  @Pattern(regexp = "^[0-9]{10}$",
                                                          message = "Mobile number must be 10 digits")
                                                  String mobileNumber) {
        cardService.createCard(mobileNumber);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ResponseDto(CardsConstants.STATUS_201, CardsConstants.MESSAGE_201));
    }

    @GetMapping("/fetch")
    public ResponseEntity<ResponseCardDto> fetchCardDetails(@Valid @RequestParam
                                                            @NotBlank(message = "Mobile number is required")
                                                            @Pattern(regexp = "^[0-9]{10}$",
                                                                    message = "Mobile number must be 10 digits")
                                                            String mobileNumber) {
        return ResponseEntity.ok(cardService.fetchCardDetails(mobileNumber));
    }

    @PutMapping("/update")
    public ResponseEntity<ResponseDto> updateCardDetails(@Valid @RequestBody RequestCardDto requestCardDto) {
        boolean isUpdated = cardService.updateCard(requestCardDto);
        if (!isUpdated) {
            return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED)
                    .body(new ResponseDto(CardsConstants.STATUS_417, CardsConstants.MESSAGE_417_UPDATE));
        }
        return ResponseEntity.ok(new ResponseDto(CardsConstants.STATUS_200, CardsConstants.MESSAGE_200));
    }

    @DeleteMapping("/delete")
    public ResponseEntity<ResponseDto> deleteCard(@Valid @RequestParam
                                                  @NotBlank(message = "Mobile number is required")
                                                  @Pattern(regexp = "^[0-9]{10}$",
                                                          message = "Mobile number must be 10 digits")
                                                  String mobileNumber) {
        boolean isDeleted = cardService.deleteCard(mobileNumber);
        if (!isDeleted) {
            return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED)
                    .body(new ResponseDto(CardsConstants.STATUS_417, CardsConstants.MESSAGE_417_DELETE));
        }
        return ResponseEntity.ok(new ResponseDto(CardsConstants.STATUS_200, CardsConstants.MESSAGE_200_DELETE));
    }


    @GetMapping("/greeting")
    public ResponseEntity<Map<String,String>> getGreeting() {
        return ResponseEntity.ok(Map.of("greeting", environment.getProperty("HELLO_WORLD", "Hello World!")));
    }

    @GetMapping("/build-info")
    public ResponseEntity<String> getImageVersion() {
        return ResponseEntity.ok(imageVersion);
    }

    @GetMapping("/contact-info")
    public ResponseEntity<CardsContactInfoDto> getAccountsContactInfo() {
        return ResponseEntity.ok(CardsContactInfoDto);
    }
}
