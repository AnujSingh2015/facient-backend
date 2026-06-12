package com.facient.event.service.consumer;

import com.facient.infra.kafka.request.PaymentRequest;
import com.facient.infra.kafka.request.PaymentStatus;
import com.facient.infra.kafka.producer.PaymentStatusProducerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class PaymentConsumer {
    private static final Logger LOGGER = LoggerFactory.getLogger(KafkaConsumer.class);
    @Autowired
    private PaymentStatusProducerService statusProducer;

    @KafkaListener(topics = "payment-request", groupId = "my-group")
    public void processPayment(PaymentRequest request) {
        LOGGER.info("Processing payment for order: {}", request.getOrderId());

        // Simulate payment logic
        PaymentStatus status = new PaymentStatus();
        status.setOrderId(request.getOrderId());
        status.setTransactionId(UUID.randomUUID().toString());
        status.setStatus("SUCCESS");

        // Send status update
        statusProducer.sendPaymentStatus(status);
    }
}

