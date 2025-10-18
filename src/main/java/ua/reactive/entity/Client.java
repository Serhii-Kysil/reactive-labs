package ua.reactive.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Client {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private ClientStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private List<Long> accountIds;
    private List<Long> creditCardIds;

    public enum ClientStatus {
        ACTIVE,
        SUSPENDED,
        BLOCKED
    }
}

