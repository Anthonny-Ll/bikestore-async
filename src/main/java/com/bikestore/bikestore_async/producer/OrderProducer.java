package com.bikestore.bikestore_async.producer;

import com.bikestore.bikestore_async.config.RabbitConfig;
import com.bikestore.bikestore_async.model.OrderMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class OrderProducer {

    private static final Logger log = LoggerFactory.getLogger(OrderProducer.class);
    private final RabbitTemplate rabbitTemplate;

    public OrderProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void publishOrder(OrderMessage order) {
        rabbitTemplate.convertAndSend(
                RabbitConfig.ORDERS_EXCHANGE,
                "",
                order
        );

        log.info("[OrderProducer] pedidoId={} | published | thread={} | timestamp={}",
                order.pedidoId(),
                Thread.currentThread().getName(),
                Instant.now());
    }
}