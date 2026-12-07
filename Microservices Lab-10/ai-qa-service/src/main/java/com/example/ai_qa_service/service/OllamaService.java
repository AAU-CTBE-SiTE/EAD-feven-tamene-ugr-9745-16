package com.example.ai_qa_service.service;

import com.example.ai_qa_service.client.AnalyticsClient;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Service
public class OllamaService {

    private final RestClient restClient;
    private final AnalyticsClient analyticsClient;

    public OllamaService(AnalyticsClient analyticsClient) {
        this.analyticsClient = analyticsClient;

        this.restClient = RestClient.builder()
                .baseUrl("http://localhost:11434")
                .build();
    }

    public String askQuestion(String question) {

        // Get real order data from Analytics Service
        String orderData = analyticsClient.getAllOrders();

        // Give the question and database data to Ollama
        String prompt = """
                You are an order management assistant.

                Answer the user's question using ONLY the database information below.

                Database information:
                %s

                User question:
                %s

                If the information is not available in the database,
                clearly say that the data is not available.
                Do not invent information.
                """.formatted(orderData, question);

        Map<String, Object> request = Map.of(
                "model", "qwen2.5:1.5b",
                "prompt", prompt,
                "stream", false
        );

        Map response = restClient.post()
                .uri("/api/generate")
                .body(request)
                .retrieve()
                .body(Map.class);

        return response.get("response").toString();
    }
}