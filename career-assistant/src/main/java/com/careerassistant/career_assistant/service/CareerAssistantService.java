package com.careerassistant.career_assistant.service;

import com.careerassistant.career_assistant.dto.EvaluationResponse;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CareerAssistantService {

    private final ChatClient chatClient;

    public CareerAssistantService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public String chat(String message) {

        return chatClient.prompt()
                .system("""
                    You are a professional AI Career Assistant.
                    Help users with career development,
                    job preparation, interview advice,
                    and professional skills.
                    Give clear and useful answers.
                    """)
                .user(message)
                .call()
                .content();
    }

    public String summarizeCv(String cvText) {

        return chatClient.prompt()
                .system("""
                    You are a professional CV analysis assistant.
                    Summarize the provided CV clearly.

                    Include:
                    1. Education
                    2. Technical skills
                    3. Work experience
                    4. Projects
                    5. Key strengths

                    Only include information present in the CV.
                    Do not invent qualifications or experience.
                    """)
                .user(cvText)
                .call()
                .content();
    }

    public List<String> generateInterviewQuestions(String jobTitle) {

        String result = chatClient.prompt()
                .system("""
                    You are a professional technical interviewer.
                    Generate 10 useful interview questions for the given job title.
                    Include technical and behavioral questions.
                    Return only the questions as a numbered list.
                    """)
                .user("Generate interview questions for: " + jobTitle)
                .call()
                .content();

        return result.lines()
                .filter(line -> !line.isBlank())
                .map(line -> line.replaceFirst("^\\s*\\d+[.)]\\s*", "").trim())
                .toList();
    }

    public EvaluationResponse evaluateAnswer(
            String jobTitle, String question, String answer) {

        return chatClient.prompt()
                .system("""
                    You are a professional technical interview evaluator.
                    Evaluate the candidate's answer fairly for the given job.

                    Return:
                    - score: an integer from 1 to 10
                    - feedback: a short explanation of the evaluation
                    - strengths: a list of positive points
                    - improvements: a list of areas to improve

                    Be constructive and do not invent information.
                    """)
                .user("""
                    Job title: %s
                    Interview question: %s
                    Candidate answer: %s
                    """.formatted(jobTitle, question, answer))
                .call()
                .entity(EvaluationResponse.class);
    }
}