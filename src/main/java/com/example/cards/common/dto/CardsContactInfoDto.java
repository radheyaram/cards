package com.example.cards.common.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;
import java.util.Map;

@ConfigurationProperties(prefix = "cards")
@Setter @Getter @ToString
public class CardsContactInfoDto {
    private Map<String, String> contactDetails;
    private String message;
    private List<String> onCallSupport;

}
