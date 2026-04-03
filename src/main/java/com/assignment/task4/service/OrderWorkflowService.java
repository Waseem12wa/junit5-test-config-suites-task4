package com.assignment.task4.service;

import java.util.concurrent.atomic.AtomicInteger;

public class OrderWorkflowService {

    private final AtomicInteger processCounter = new AtomicInteger(0);

    public String createOrder(String customerId) {
        if (customerId == null || customerId.isBlank()) {
            throw new IllegalArgumentException("Customer ID is required");
        }
        processCounter.incrementAndGet();
        return "ORDER-" + customerId;
    }

    public String verifyPayment(String orderId, boolean paid) {
        if (orderId == null || orderId.isBlank()) {
            throw new IllegalArgumentException("Order ID is required");
        }
        processCounter.incrementAndGet();
        return paid ? "PAYMENT-VERIFIED" : "PAYMENT-FAILED";
    }

    public String shipOrder(String orderId, String paymentStatus) {
        if (!"PAYMENT-VERIFIED".equals(paymentStatus)) {
            throw new IllegalStateException("Order cannot be shipped before payment verification");
        }
        processCounter.incrementAndGet();
        return "SHIPPED-" + orderId;
    }

    public int getProcessCounter() {
        return processCounter.get();
    }
}
