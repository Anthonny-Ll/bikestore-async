package com.bikestore.bikestore_async.consumer;

import com.bikestore.bikestore_async.config.RabbitConfig;
import com.bikestore.bikestore_async.model.OrderMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class EmailWorker {

    private static final Logger log = LoggerFactory.getLogger(EmailWorker.class);

    @RabbitListener(queues = RabbitConfig.EMAIL_QUEUE)
    public void processEmail(OrderMessage order) {

        if (!"PAID".equals(order.paymentStatus())) {
            log.info("[EmailWorker] pedidoId={} | IGNORED (paymentStatus={}) | thread={} | timestamp={}",
                    order.pedidoId(),
                    order.paymentStatus(),
                    Thread.currentThread().getName(),
                    Instant.now());
            return;
        }

        log.info("[EmailWorker] pedidoId={} | email=sent | customerId={} | thread={} | timestamp={}",
                order.pedidoId(),
                order.customerId(),
                Thread.currentThread().getName(),
                Instant.now());

        System.out.printf("📧 Email enviado a cliente %s — Pedido %s por %.2f€%n",
                order.customerId(), order.pedidoId(), order.total());
    }
}