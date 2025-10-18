package ua.reactive.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreditCard {
    private Long id;
    private String cardNumber;
    private String cardHolderName;
    private LocalDate expiryDate;
    private String cvv;
    private CardType cardType;
    private Long accountId;
    private Long clientId;
    private LocalDateTime createdAt;

    public enum CardType {
        VISA,
        MASTERCARD,
        AMERICAN_EXPRESS,
        MAESTRO
    }
}
