package com.careerassistant.career_assistant.controller;

import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/career")
public class SemanticSearchController {

    private final VectorStore vectorStore;

    public SemanticSearchController(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    @PostMapping("/add-knowledge")
    public Map<String, String> addKnowledge(
            @RequestBody Map<String, String> request) {

        String content = request.get("content");

        vectorStore.add(List.of(new Document(content)));

        return Map.of("message", "Career information added successfully");
    }

    @GetMapping("/semantic-search")
    public List<String> search(@RequestParam String query) {

        return vectorStore.similaritySearch(query)
                .stream()
                .map(Document::getText)
                .toList();
    }
}