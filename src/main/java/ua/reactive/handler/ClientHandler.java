package ua.reactive.handler;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import ua.reactive.entity.Client;

import java.time.LocalDateTime;
import java.util.Arrays;

@Component
public class ClientHandler {

    public Mono<ServerResponse> getClients(ServerRequest request) {
        Flux<Client> clients = Flux.just(
                new Client(1L, "Іван", "Петренко", "ivan.petrenko@example.com", "+380501234567",
                        Client.ClientStatus.ACTIVE, LocalDateTime.now().minusYears(2), LocalDateTime.now(),
                        Arrays.asList(1L, 2L), Arrays.asList(1L, 2L)),
                new Client(2L, "Марія", "Коваленко", "maria.kovalenko@example.com", "+380672345678",
                        Client.ClientStatus.ACTIVE, LocalDateTime.now().minusYears(1), LocalDateTime.now(),
                        Arrays.asList(3L), Arrays.asList(3L)),
                new Client(3L, "Олександр", "Шевченко", "oleksandr.shevchenko@example.com", "+380933456789",
                        Client.ClientStatus.BLOCKED, LocalDateTime.now().minusMonths(6), LocalDateTime.now().minusDays(10),
                        Arrays.asList(4L), Arrays.asList(4L))
        );

        return ServerResponse
                .ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(clients, Client.class);
    }
}
