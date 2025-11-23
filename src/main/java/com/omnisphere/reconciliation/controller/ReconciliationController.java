package com.omnisphere.reconciliation.controller;

import org.springframework.web.bind.annotation.*;
import com.omnisphere.reconciliation.client.PaymentgatewayClient;
@RestController
@RequestMapping("/reconciliation")
public class ReconciliationController {
    private final PaymentgatewayClient paymentgatewayClient;
    public ReconciliationController(PaymentgatewayClient paymentgatewayClient) {
        this.paymentgatewayClient = paymentgatewayClient;
    }

    @GetMapping("/{id}")
    public String getReconciliation(@PathVariable String id) {
        String paymentgatewayData = paymentgatewayClient.fetchPaymentgateway(id);        return "reconciliation-service data for ID: " + id;
    }
}
