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

## 3. Main Features

1. **AI Career Chat:** Provides career guidance and professional advice.
2. **CV Summarization:** Summarizes CV content and identifies important skills and experience.
3. **Interview Question Generator:** Generates interview questions based on a job title.
4. **Interview Answer Evaluation:** Evaluates answers and provides scores and feedback.
5. **Conversation Memory:** Maintains conversation context using conversation IDs.
6. **Text Embeddings:** Converts text into numerical vector representations.
7. **Semantic Search:** Finds relevant career information based on meaning.
8. **RAG:** Uses retrieved career information to improve AI responses.
9. **Java Tool Calling:** Uses Java methods to provide career-related advice.

## 4. API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/career/chat` | AI career chat |
| POST | `/api/career/summarize-cv` | Summarize CV |
| POST | `/api/career/interview-questions` | Generate interview questions |
| POST | `/api/career/evaluate-answer` | Evaluate an interview answer |
| GET | `/api/career/embedding` | Generate text embeddings |
| POST | `/api/career/add-knowledge` | Add career knowledge |
| GET | `/api/career/semantic-search` | Search stored knowledge |

## 5. Installation and Setup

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

## 6. Testing

The REST API endpoints were tested using Postman.

Example chat request:

**POST** `/api/career/chat`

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

## 7. Conclusion

The AI Career Assistant demonstrates how Spring AI can integrate Large Language Models into a Java application. It combines AI chat, structured responses, embeddings, semantic search, RAG, conversation memory, and tool calling to provide career development support.

---

**Project:** AI Career Assistant  
**Course:** Spring AI Lab 12