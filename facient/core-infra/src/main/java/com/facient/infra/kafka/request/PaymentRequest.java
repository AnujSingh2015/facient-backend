package com.facient.infra.kafka.request;

import lombok.Data;

@Data
public class PaymentRequest {
    private String orderId;
    private double amount;
    private String paymentMethod;
}
