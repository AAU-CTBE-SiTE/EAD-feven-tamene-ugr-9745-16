package com.careerassistant.career_assistant.dto;

import jakarta.validation.constraints.NotBlank;

public record CvRequest(
        @NotBlank(message = "CV text cannot be empty")
        String cvText
) {
}