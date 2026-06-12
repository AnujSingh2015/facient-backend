package com.facient.infra.kafka.producer;

import com.facient.infra.kafka.request.PaymentRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class PaymentProducer {

    private static final Logger LOGGER = LoggerFactory.getLogger(PaymentProducer.class);

    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;

    private static final String TOPIC = "payment-request";

    public void sendPaymentRequest(PaymentRequest request) {
        LOGGER.info("Payment request sent for order: isTrans: {} {}", request.getOrderId(), kafkaTemplate.isTransactional());
        kafkaTemplate.send(TOPIC, request);
    }
}
