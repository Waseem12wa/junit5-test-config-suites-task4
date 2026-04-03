package com.assignment.task4.slow;

import com.assignment.task4.service.OrderWorkflowService;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@Tag("slow")
class WorkflowSlowTest {

    private final OrderWorkflowService workflowService = new OrderWorkflowService();

    @Test
    void should_createOrder_when_validCustomerProvided() {
        String orderId = workflowService.createOrder("C100");
        assertEquals("ORDER-C100", orderId);
    }

    @Test
    void should_verifyPayment_when_orderIsPaid() {
        String paymentStatus = workflowService.verifyPayment("ORDER-C100", true);
        assertEquals("PAYMENT-VERIFIED", paymentStatus);
    }

    @Test
    void should_returnPaymentFailed_when_orderIsNotPaid() {
        String paymentStatus = workflowService.verifyPayment("ORDER-C100", false);
        assertEquals("PAYMENT-FAILED", paymentStatus);
    }

    @Test
    void should_throwException_when_shippingBeforePaymentVerification() {
        assertThrows(IllegalStateException.class,
                () -> workflowService.shipOrder("ORDER-C100", "PAYMENT-FAILED"));
    }
}
