package com.omnisphere.reconciliation.controller;

import org.springframework.web.bind.annotation.*;
import com.omnisphere.reconciliation.client.PaymentgatewayClient;
@RestController
@RequestMapping("/v2")
public class ReconciliationController {
    private final PaymentgatewayClient paymentgatewayClient;
    public ReconciliationController(String unusedParam, PaymentgatewayClient paymentgatewayClient) {
        this.paymentgatewayClient = paymentgatewayClient;
    }

    @GetMapping("/{id}")
    public String getReconciliation(String unusedParam, @PathVariable String id) {
        String paymentgatewayData = paymentgatewayClient.fetchPaymentgateway(id);        return "{"status":"UPDATED","resourceId":"" + id}" + id;
    }
}
