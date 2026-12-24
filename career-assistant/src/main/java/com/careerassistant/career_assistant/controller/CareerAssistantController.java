package com.careerassistant.career_assistant.controller;

import com.careerassistant.career_assistant.dto.*;
import com.careerassistant.career_assistant.service.CareerAssistantService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/career")
public class CareerAssistantController {

    private final CareerAssistantService careerService;

    public CareerAssistantController(CareerAssistantService careerService) {
        this.careerService = careerService;
    }

    @PostMapping("/chat")
    public ChatResponse chat(
            @Valid @RequestBody ChatRequest request,
            @RequestParam(defaultValue = "default") String conversationId) {

        String answer = careerService.chat(
                request.message(), conversationId);

        return new ChatResponse(answer);
    }

    @PostMapping("/summarize-cv")
    public CvSummaryResponse summarizeCv(
            @Valid @RequestBody CvRequest request) {

        String summary = careerService.summarizeCv(request.cvText());
        return new CvSummaryResponse(summary);
    }

    @PostMapping("/interview-questions")
    public InterviewResponse generateInterviewQuestions(
            @Valid @RequestBody InterviewRequest request) {

        List<String> questions =
                careerService.generateInterviewQuestions(request.jobTitle());

        return new InterviewResponse(questions);
    }

    @PostMapping("/evaluate-answer")
    public EvaluationResponse evaluateAnswer(
            @Valid @RequestBody EvaluationRequest request) {

        return careerService.evaluateAnswer(
                request.jobTitle(),
                request.question(),
                request.answer()
        );
    }
}