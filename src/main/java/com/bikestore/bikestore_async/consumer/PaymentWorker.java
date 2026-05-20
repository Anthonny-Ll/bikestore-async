package com.bikestore.bikestore_async.consumer;

import com.bikestore.bikestore_async.config.RabbitConfig;
import com.bikestore.bikestore_async.model.OrderMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Random;

@Component
public class PaymentWorker {

    private static final Logger log = LoggerFactory.getLogger(PaymentWorker.class);
    private static final Random random = new Random();

    @RabbitListener(queues = RabbitConfig.PAYMENT_QUEUE)
    public void processPayment(OrderMessage order) {
        boolean success = random.nextBoolean();

        if (success) {
            log.info("[PaymentWorker] pedidoId={} | PAID | thread={} | timestamp={}",
                    order.pedidoId(),
                    Thread.currentThread().getName(),
                    Instant.now());
        } else {
            log.warn("[PaymentWorker] pedidoId={} | FAILED | thread={} | timestamp={}",
                    order.pedidoId(),
                    Thread.currentThread().getName(),
                    Instant.now());

            throw new RuntimeException("Fallo simulado en cobro del pedido: " + order.pedidoId());
        }
    }
}