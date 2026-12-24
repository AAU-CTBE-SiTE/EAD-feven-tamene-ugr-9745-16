package com.careerassistant.career_assistant.controller;

import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/career")
public class EmbeddingController {

    private final EmbeddingModel embeddingModel;

    public EmbeddingController(EmbeddingModel embeddingModel) {
        this.embeddingModel = embeddingModel;
    }

    @GetMapping("/embedding")
    public Map<String, Object> generateEmbedding(
            @RequestParam String text) {

        float[] vector = embeddingModel.embed(text);

        return Map.of(
                "originalText", text,
                "vectorDimensions", vector.length,
                "embedding", vector
        );
    }
}