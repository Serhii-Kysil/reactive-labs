package ua.reactive.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Payment {
    private Long id;
    private Long accountId;
    private BigDecimal amount;
    private String currency;
    private PaymentType paymentType;
    private PaymentStatus status;
    private String description;
    private String recipientAccount;
    private LocalDateTime createdAt;
    private LocalDateTime processedAt;

    public enum PaymentType {
        TRANSFER,
        WITHDRAWAL,
        DEPOSIT,
        PURCHASE,
        REFUND
    }

    public enum PaymentStatus {
        PENDING,
        PROCESSING,
        COMPLETED,
        FAILED,
        CANCELLED
    }
}
