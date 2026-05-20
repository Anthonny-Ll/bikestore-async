package com.bikestore.bikestore_async.model;

public record OrderMessage(
        String pedidoId,
        String customerId,
        double total,
        String paymentStatus
) {}