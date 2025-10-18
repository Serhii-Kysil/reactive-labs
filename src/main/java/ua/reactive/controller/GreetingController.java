package ua.reactive.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;
import ua.reactive.entity.Greeting;

@RestController
public class GreetingController {

    @GetMapping("/greeting")
    public Mono<Greeting> getGreeting() {
        return Mono.just(new Greeting("Hello, Spring"));
    }
}
