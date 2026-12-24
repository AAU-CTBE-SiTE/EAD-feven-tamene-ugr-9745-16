package com.careerassistant.career_assistant.dto;

import jakarta.validation.constraints.NotBlank;

public record InterviewRequest(
        @NotBlank(message = "Job title cannot be empty")
        String jobTitle
) {}