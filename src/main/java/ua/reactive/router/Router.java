package ua.reactive.router;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.server.RequestPredicates;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;
import ua.reactive.handler.*;

import static org.springframework.web.reactive.function.server.RequestPredicates.accept;

@Configuration(proxyBeanMethods = false)
public class Router {

    @Bean
    public RouterFunction<ServerResponse> route( AccountHandler accountHandler,
                                                 ClientHandler clientHandler,
                                                 CreditCardHandler creditCardHandler,
                                                 PaymentHandler paymentHandler) {

        return RouterFunctions
                .route(RequestPredicates.GET("/accounts").and(accept(MediaType.APPLICATION_JSON)), accountHandler::getAccounts)
                .andRoute(RequestPredicates.GET("/clients").and(accept(MediaType.APPLICATION_JSON)), clientHandler::getClients)
                .andRoute(RequestPredicates.GET("/credit_cards").and(accept(MediaType.APPLICATION_JSON)), creditCardHandler::getCreditCards)
                .andRoute(RequestPredicates.GET("/payments").and(accept(MediaType.APPLICATION_JSON)), paymentHandler::getPayments);
    }
}

