package com.careerassistant.career_assistant.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

@Component
public class CareerTools {

    @Tool(description = "Get career preparation advice for a job title")
    public String getCareerAdvice(String jobTitle) {

        return switch (jobTitle.toLowerCase()) {
            case "java developer" ->
                    "Study Java, OOP, Spring Boot, REST APIs, MySQL and Git.";

            case "frontend developer" ->
                    "Study HTML, CSS, JavaScript, React and responsive design.";

            case "backend developer" ->
                    "Study Java, Spring Boot, databases, REST APIs and security.";

            default ->
                    "Research the required skills, practice projects, and prepare for technical interviews.";
        };
    }
}