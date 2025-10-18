package ua.reactive.handler;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import ua.reactive.entity.Payment;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Component
public class PaymentHandler {

    public Mono<ServerResponse> getPayments(ServerRequest request) {
        Flux<Payment> payments = Flux.just(
                new Payment(1L, 1L, new BigDecimal("500.00"), "UAH", Payment.PaymentType.TRANSFER,
                        Payment.PaymentStatus.COMPLETED, "Оплата за послуги", "UA987654321098765432109876543",
                        LocalDateTime.now().minusDays(5), LocalDateTime.now().minusDays(5)),
                new Payment(2L, 1L, new BigDecimal("1200.00"), "UAH", Payment.PaymentType.DEPOSIT,
                        Payment.PaymentStatus.COMPLETED, "Поповнення рахунку", null,
                        LocalDateTime.now().minusDays(2), LocalDateTime.now().minusDays(2)),
                new Payment(3L, 2L, new BigDecimal("350.50"), "UAH", Payment.PaymentType.PURCHASE,
                        Payment.PaymentStatus.PROCESSING, "Покупка в магазині", "UA456789012345678901234567890",
                        LocalDateTime.now().minusHours(2), null)
        );

        return ServerResponse
                .ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(payments, Payment.class);
    }
}
