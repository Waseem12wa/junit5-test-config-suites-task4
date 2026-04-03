package com.assignment.task4.integration;

import com.assignment.task4.service.OrderWorkflowService;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import static org.junit.jupiter.api.Assertions.assertEquals;

@Tag("integration")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class OrderIntegrationTest {

    private static final OrderWorkflowService workflowService = new OrderWorkflowService();
    private static String orderId;
    private static String paymentStatus;

    @Test
    @Order(1)
    void should_createOrder_when_workflowStarts() {
        orderId = workflowService.createOrder("C200");
        assertEquals("ORDER-C200", orderId);
    }

    @Test
    @Order(2)
    void should_verifyPayment_when_orderIsCreated() {
        paymentStatus = workflowService.verifyPayment(orderId, true);
        assertEquals("PAYMENT-VERIFIED", paymentStatus);
    }

    @Test
    @Order(3)
    void should_shipOrder_when_paymentIsVerified() {
        String shippingStatus = workflowService.shipOrder(orderId, paymentStatus);
        assertEquals("SHIPPED-ORDER-C200", shippingStatus);
    }

    @Test
    @Order(4)
    void should_incrementCounter_when_fullWorkflowExecutes() {
        assertEquals(3, workflowService.getProcessCounter());
    }
}
