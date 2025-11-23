package com.omnisphere.reconciliation.client;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class PaymentgatewayClient {

    private final WebClient client = WebClient.create("http://payment-gateway:8080");

    public String fetchPaymentgateway(String id) {
        return client.get()
                .uri("/v2/paymentgateway/" + id)
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}
