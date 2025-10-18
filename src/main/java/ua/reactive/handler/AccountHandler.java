package ua.reactive.handler;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import ua.reactive.entity.Account;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Component
public class AccountHandler {

    public Mono<ServerResponse> getAccounts(ServerRequest request) {
        Flux<Account> accounts = Flux.just(
                new Account(1L, "UA123456789012345678901234567", new BigDecimal("15000.50"), "UAH",
                        Account.AccountStatus.ACTIVE, 1L, LocalDateTime.now().minusMonths(6), LocalDateTime.now()),
                new Account(2L, "UA987654321098765432109876543", new BigDecimal("5230.75"), "UAH",
                        Account.AccountStatus.ACTIVE, 1L, LocalDateTime.now().minusMonths(3), LocalDateTime.now()),
                new Account(3L, "UA456789012345678901234567890", new BigDecimal("0.00"), "UAH",
                        Account.AccountStatus.BLOCKED, 2L, LocalDateTime.now().minusMonths(12), LocalDateTime.now().minusDays(5))
        );

        return ServerResponse
                .ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(accounts, Account.class);
    }
}
