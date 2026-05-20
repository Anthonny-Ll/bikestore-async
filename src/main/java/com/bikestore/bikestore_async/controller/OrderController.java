package com.bikestore.bikestore_async.controller;

import com.bikestore.bikestore_async.model.OrderMessage;
import com.bikestore.bikestore_async.producer.OrderProducer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderProducer orderProducer;

    public OrderController(OrderProducer orderProducer) {
        this.orderProducer = orderProducer;
    }

    @PostMapping("/confirm")
    public ResponseEntity<String> confirmOrder(@RequestBody OrderRequest request) {
        String pedidoId = "ORD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        OrderMessage message = new OrderMessage(
                pedidoId,
                request.customerId(),
                request.total(),
                "PENDING"
        );

        orderProducer.publishOrder(message);

        return ResponseEntity.accepted()
                .body("Pedido encolado: " + pedidoId);
    }

    public record OrderRequest(String customerId, double total) {}
}