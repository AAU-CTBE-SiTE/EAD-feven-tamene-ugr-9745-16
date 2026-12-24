# AI Career Assistant

## 1. Project Description

AI Career Assistant is a Spring Boot application powered by Spring AI and Ollama. It helps users prepare for their careers through AI-powered career guidance, CV summarization, interview question generation, and interview answer evaluation.

The application uses a locally running Qwen 2.5 (1.5B) model to generate responses through REST APIs.

## 2. Technologies Used

- Java 21
- Spring Boot
- Spring AI
- Ollama
- Qwen 2.5 (1.5B)
- Maven
- REST API
- Postman

## 3. Spring AI Concepts

### ChatModel
ChatModel is the core abstraction in Spring AI that provides a common interface for interacting with AI language models.

### OllamaChatModel
OllamaChatModel connects Spring AI to locally running language models through Ollama.

### ChatClient
ChatClient provides a simple, fluent API for sending prompts and receiving AI-generated responses.

Example:
```java
chatClient.prompt()
    .user("What should I study to become a Java developer?")
    .call()
    .content();
```

### Spring Boot Auto-Configuration
Spring Boot automatically configures the required Spring AI components based on the dependencies and application properties.

### Constructor Injection
The application uses constructor injection to provide ChatClient.Builder to the service class.

```java
public CareerAssistantService(ChatClient.Builder builder) {
    this.chatClient = builder.build();
}
```

## 4. Main Features

1. **AI Career Chat** – Provides career guidance and professional development advice.
2. **CV Summarization** – Summarizes CV information, including education, skills, experience, and projects.
3. **Interview Question Generation** – Generates technical and behavioral interview questions based on a job title.
4. **Interview Answer Evaluation** – Evaluates answers and provides scores, feedback, strengths, and improvements.

## 5. REST API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/career/chat` | Career guidance |
| POST | `/api/career/summarize-cv` | CV summarization |
| POST | `/api/career/interview-questions` | Generate interview questions |
| POST | `/api/career/evaluate-answer` | Evaluate interview answers |

## 6. Configuration

The application uses the following settings in `application.properties`:

```properties
spring.application.name=career-assistant
server.port=8080
spring.ai.ollama.base-url=http://localhost:11434
spring.ai.ollama.chat.model=qwen2.5:1.5b
```

## 7. Running the Application

**Prerequisites:**
- Java 21
- Ollama
- Maven

**Steps:**

1. Clone the repository.
2. Pull the AI model:

```bash
ollama pull qwen2.5:1.5b
```

3. Start Ollama.
4. Run the Spring Boot application:

```bash
mvn spring-boot:run
```

The application runs at:

`http://localhost:8080`

## 8. Testing

The REST API endpoints were tested using HTTP POST requests with JSON request bodies. All four features returned successful responses during manual testing.

## 9. Conclusion

AI Career Assistant demonstrates the integration of Spring AI with a locally running Ollama language model. It uses ChatClient, ChatModel, constructor injection, and Spring Boot auto-configuration to provide AI-powered career assistance through REST APIs.

**Project:** AI Career Assistant  
**Course:** Spring AI Lab 12