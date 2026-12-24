# AI Career Assistant

## 1. Project Description

AI Career Assistant is a Spring Boot application powered by Spring AI and Ollama. It helps users prepare for their careers through AI-powered career guidance, CV summarization, interview preparation, and answer evaluation.

The application also demonstrates conversation memory, text embeddings, semantic search, Retrieval-Augmented Generation (RAG), and Java tool calling.

## 2. Technologies Used

- Java 21
- Spring Boot
- Spring AI
- Ollama
- Qwen 2.5 (1.5B)
- Nomic Embed Text
- Maven
- REST API
- Postman

## 3. Spring AI Core Concepts

### 3.1 ChatModel

ChatModel is an abstraction in Spring AI that provides a standard way to communicate with chat-based AI models. It accepts prompts and generates responses.

### 3.2 OllamaChatModel

OllamaChatModel is an implementation of ChatModel that connects Spring AI to AI models running through Ollama. In this project, it communicates with the locally running Qwen 2.5 model.

### 3.3 ChatClient

ChatClient is a higher-level API that simplifies communication with AI models. It helps developers create prompts, send messages, configure instructions, and receive AI-generated responses.

Example:

```java
String response = chatClient.prompt()
        .user(message)
        .call()
        .content();
```

### 3.4 Spring Boot Auto-Configuration

Spring Boot auto-configuration automatically configures application components based on the dependencies and properties available in the project.

In this project, the Spring AI Ollama starter helps configure the Ollama connection and related AI components, reducing manual configuration.

### 3.5 Constructor Injection

Constructor injection is a dependency injection technique where required objects are provided through a class constructor.

Example:

```java
public CareerAssistantService(ChatClient.Builder builder) {
    this.chatClient = builder.build();
}
```

It makes dependencies explicit and improves testability.

### 3.6 REST API Integration

Spring Boot REST controllers expose AI functionality through HTTP endpoints. In this project, users can send requests through Postman and receive AI-generated responses.

## 4. Main Features

1. **AI Career Chat:** Provides career guidance and professional advice.
2. **CV Summarization:** Summarizes CV content and identifies important skills and experience.
3. **Interview Question Generator:** Generates interview questions based on a job title.
4. **Interview Answer Evaluation:** Evaluates answers and provides scores and feedback.
5. **Conversation Memory:** Maintains conversation context using conversation IDs.
6. **Text Embeddings:** Converts text into numerical vector representations.
7. **Semantic Search:** Finds relevant career information based on meaning.
8. **RAG:** Uses retrieved career information to improve AI responses.
9. **Java Tool Calling:** Uses Java methods to provide career-related advice.

## 5. API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/career/chat` | AI career chat |
| POST | `/api/career/summarize-cv` | Summarize CV |
| POST | `/api/career/interview-questions` | Generate interview questions |
| POST | `/api/career/evaluate-answer` | Evaluate an interview answer |
| GET | `/api/career/embedding` | Generate text embeddings |
| POST | `/api/career/add-knowledge` | Add career knowledge |
| GET | `/api/career/semantic-search` | Search stored knowledge |

## 6. Installation and Setup

### Requirements

- Java 21
- Maven
- Ollama
- Postman

### Step 1: Clone the Project

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
cd career-assistant
```

### Step 2: Download Ollama Models

```bash
ollama pull qwen2.5:1.5b
ollama pull nomic-embed-text
```

### Step 3: Configure Application

Update `src/main/resources/application.properties`:

```properties
spring.application.name=career-assistant
server.port=8080

spring.ai.ollama.base-url=http://localhost:11434
spring.ai.ollama.chat.model=qwen2.5:1.5b
spring.ai.ollama.embedding.model=nomic-embed-text
```

### Step 4: Run the Application

Run the main class:

`CareerAssistantApplication.java`

Or use Maven:

```bash
mvn spring-boot:run
```

The application runs at:

`http://localhost:8080`

Make sure Ollama is running before starting the application.

## 7. Testing

The REST API endpoints were tested using Postman.

### Example Chat Request

**POST** `/api/career/chat`

Request body:

```json
{
  "message": "What should I study to become a Java developer?"
}
```

Example response:

```json
{
  "response": "To become a Java developer, study Java fundamentals, OOP, Spring Boot, REST APIs, MySQL, and Git."
}
```

### Example Interview Question Request

**POST** `/api/career/interview-questions`

```json
{
  "jobTitle": "Java Developer"
}
```

### Example CV Summarization Request

**POST** `/api/career/summarize-cv`

```json
{
  "cvText": "Education: Computer Science. Skills: Java, Spring Boot, MySQL."
}
```

## 8. Conclusion

The AI Career Assistant demonstrates how Spring AI can integrate Large Language Models into a Java application. It combines AI chat, structured responses, embeddings, semantic search, RAG, conversation memory, and tool calling to provide career development support.

---

**Project:** AI Career Assistant  
**Course:** Spring AI Lab 12