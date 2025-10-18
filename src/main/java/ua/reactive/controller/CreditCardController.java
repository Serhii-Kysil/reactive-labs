package ua.reactive.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import ua.reactive.entity.CreditCard;

import java.time.LocalDate;
import java.time.LocalDateTime;

@RestController
public class CreditCardController {

    @GetMapping("/credit_cards")
    public Flux<CreditCard> getCreditCards() {
        return Flux.just(
                new CreditCard(1L, "4441111111111111", "IVAN PETRENKO", LocalDate.of(2027, 12, 31),
                        "123", CreditCard.CardType.VISA, 1L, 1L, LocalDateTime.now().minusYears(2)),
                new CreditCard(2L, "5555222222222222", "IVAN PETRENKO", LocalDate.of(2026, 8, 31),
                        "456", CreditCard.CardType.MASTERCARD, 2L, 1L, LocalDateTime.now().minusYears(1)),
                new CreditCard(3L, "4441333333333333", "MARIA KOVALENKO", LocalDate.of(2028, 3, 31),
                        "789", CreditCard.CardType.VISA, 3L, 2L, LocalDateTime.now().minusMonths(6))
        );
    }
}
