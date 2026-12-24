package com.careerassistant.career_assistant.dto;

import java.util.List;

public record EvaluationResponse(
        int score,
        String feedback,
        List<String> strengths,
        List<String> improvements
) {}