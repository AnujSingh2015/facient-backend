package com.facient.infra.kafka.request;

import lombok.Data;

@Data
public class PaymentStatus {
    private String orderId;
    private String status;   // SUCCESS / FAILED
    private String transactionId;
}
