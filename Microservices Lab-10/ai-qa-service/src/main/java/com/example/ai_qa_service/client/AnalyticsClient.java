package com.example.ai_qa_service.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class AnalyticsClient {

    private final RestClient restClient;

    public AnalyticsClient() {
        this.restClient = RestClient.builder()
                .baseUrl("http://localhost:8083")
                .build();
    }

    public String getAllOrders() {
        return restClient.get()
                .uri("/analytics/orders")
                .retrieve()
                .body(String.class);
    }
}