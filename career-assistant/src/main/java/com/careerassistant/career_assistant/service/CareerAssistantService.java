package com.careerassistant.career_assistant.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;
import com.careerassistant.career_assistant.dto.EvaluationResponse;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import com.careerassistant.career_assistant.tools.CareerTools;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.document.Document;

import java.util.List;

@Service
public class CareerAssistantService {

    private final ChatClient chatClient;
    private final CareerTools careerTools;
    private final VectorStore vectorStore;

    public CareerAssistantService(
            ChatClient.Builder builder,
            CareerTools careerTools,
            VectorStore vectorStore) {

        this.careerTools = careerTools;
        this.vectorStore = vectorStore;

        ChatMemory chatMemory = MessageWindowChatMemory.builder()
                .maxMessages(20)
                .build();

        this.chatClient = builder
                .defaultAdvisors(
                        MessageChatMemoryAdvisor.builder(chatMemory).build()
                )
                .build();
    }

    public String chat(String message, String conversationId) {

          List<Document> documents = vectorStore.similaritySearch(message);


        String context = documents.isEmpty()
                ? "No relevant stored career information was found."
                : documents.stream()
                .map(Document::getText)
                .collect(java.util.stream.Collectors.joining("\n"));

        return chatClient.prompt()
                .system("""
                    You are a professional AI Career Assistant.

                    Help users with career development,
                    job preparation, interview advice,
                    and professional skills.

                    Use the provided career knowledge when relevant.
                    Do not invent facts from the stored information.
                    If the information is insufficient, say so.

                    Available career knowledge:
                    """ + context)
                .user(message)
                .tools(careerTools)
                .advisors(a -> a.param(
                        ChatMemory.CONVERSATION_ID, conversationId))
                .call()
                .content();
    }
    public  String summarizeCv(String cvText) {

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