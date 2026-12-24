package com.careerassistant.career_assistant.dto;

import jakarta.validation.constraints.NotBlank;

public record EvaluationRequest(
        @NotBlank String jobTitle,
        @NotBlank String question,
        @NotBlank String answer
) {}
