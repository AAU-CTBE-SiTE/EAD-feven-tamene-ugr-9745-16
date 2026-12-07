
package com.example.ai_qa_service.controller;

import com.example.ai_qa_service.service.OllamaService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/ai")
public class AiController {

    private final OllamaService ollamaService;

    public AiController(OllamaService ollamaService) {
        this.ollamaService = ollamaService;
    }

    @PostMapping("/ask")
    public Map<String, String> ask(
            @RequestBody Map<String, String> request) {

        String question = request.get("question");
        String answer = ollamaService.askQuestion(question);

        return Map.of(
                "question", question,
                "answer", answer
        );
    }
}
