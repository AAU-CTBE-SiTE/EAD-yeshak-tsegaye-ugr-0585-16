# Spring AI — Local Ollama Integration Lab


## 1. Overview

This project demonstrates how to integrate a locally running AI model with a Spring Boot application using Spring AI and Ollama.

Users submit questions through a REST endpoint, and the application generates natural-language responses using Llama 3.2.

## 2. Technologies

| Technology | Version |
|---|---|
| Java | 21 |
| Spring Boot | 4.2.1 |
| Spring AI | 2.1.1 |
| Ollama | 0.40.21 |
| AI Model | llama3.2 |
| Build Tool | Maven |
| Testing | JUnit, Mockito, MockMvc and curl |

## 3. Assignment Requirements

- [x] Run and test an Ollama model independently of Spring.
- [x] Create a Spring Boot project with the Spring AI Ollama starter.
- [x] Explain ChatModel, OllamaChatModel, ChatClient and auto-configuration.
- [x] Use constructor injection to implement a ChatClient-backed service.
- [x] Expose an AI interaction through a REST endpoint and test using curl.

## 4. Architecture

```mermaid
flowchart TD
    A[Client / curl] --> B[AiChatController]
    B --> C[AiChatService]
    C --> D[ChatClient]
    D --> E[OllamaChatModel]
    E --> F[Local Ollama Server]
    F --> G[Llama 3.2]
```

The Spring Boot application receives HTTP requests on port 8092 and communicates with Ollama on port 11434.

## 5. Spring AI Concepts

### ChatModel

ChatModel is an abstraction provided by Spring AI for interacting with conversational AI models. It defines a common contract for submitting prompts and receiving generated responses independently of a specific AI provider.

### OllamaChatModel

OllamaChatModel is the Ollama-specific implementation of ChatModel. It communicates with the local Ollama server and allows Spring applications to use installed models such as Llama 3.2.

### ChatClient

ChatClient is a high-level fluent API that simplifies interaction with AI models. It allows developers to define system instructions, submit user messages and retrieve generated responses.

```java
chatClient.prompt()
    .user(question)
    .call()
    .content();
```

### Spring Boot Auto-configuration

Spring Boot auto-configuration automatically creates and configures the required components based on the dependencies available in the application and its configuration properties.

The Spring AI Ollama starter enables configuration of the Ollama chat model and provides a ChatClient.Builder that can be injected into the service.

This removes the need to manually configure the complete AI client infrastructure.

## 6. Constructor Injection

The application uses constructor injection to obtain its ChatClient.Builder dependency.

```java
public AiChatService(ChatClient.Builder chatClientBuilder) {
    this.chatClient = chatClientBuilder.build();
}
```

Constructor injection makes dependencies explicit, improves testability and allows the application to maintain immutable dependency references.

## 7. Application Configuration

```properties
spring.application.name=spring-ai-lab

server.port=8092

spring.ai.model.chat=ollama
spring.ai.model.embedding=none

spring.ai.ollama.base-url=http://localhost:11434
spring.ai.ollama.chat.model=llama3.2
spring.ai.ollama.chat.temperature=0.3
```

The application runs locally and does not require an external AI API key.

## 8. Running the Application

### Verify Ollama independently

```powershell
ollama --version
ollama list
ollama run llama3.2 "What is Spring AI?"
```

If the model is not installed:

```powershell
ollama pull llama3.2
```

Ensure Ollama is running before starting the Spring Boot application.

### Start Spring Boot

From the spring-ai-lab directory:

```powershell
.\mvnw.cmd spring-boot:run
```

## 9. REST API

**Method:** POST

**Endpoint:** http://localhost:8092/api/ai/chat

**Content-Type:** application/json

### Example Request

```json
{
  "question": "What is the capital city of Ethiopia? Answer briefly."
}
```

### Actual Example Response

```json
{
  "question": "What is the capital city of Ethiopia? Answer briefly.",
  "answer": "Addis Ababa is the capital city of Ethiopia."
}
```

AI-generated wording may vary between requests.

### Test with curl on Windows

```powershell
$requestFile = Join-Path $env:TEMP "spring-ai-request.json"

'{"question":"Explain Spring AI in two sentences."}' |
    Set-Content $requestFile -Encoding ASCII

curl.exe -sS -X POST "http://localhost:8092/api/ai/chat" `
    -H "Content-Type: application/json" `
    --data-binary "@$requestFile" `
    -w '\nHTTP Status: %{http_code}\n'
```

## 10. Input Validation

The API uses Jakarta Bean Validation through @Valid and @NotBlank.

Empty or missing questions are rejected with HTTP 400 Bad Request before reaching the AI service.

## 11. Testing Results

### Live API Testing

| Test | HTTP Status | Result |
|---|---|---|
| Valid AI question | 200 | PASS |
| Empty question | 400 | PASS |
| Missing question | 400 | PASS |
| Ethiopia capital question | 200 | PASS |

### Automated Testing

```powershell
.\mvnw.cmd clean test
```

| Test | Passed |
|---|---:|
| Application context | 1 |
| AI service | 1 |
| REST controller | 3 |
| Total | 5 |

All five automated tests passed. Mockito is used to isolate the AI service and controller behavior from real model inference.

## 12. Project Structure

```text
spring-ai-lab/
├── docs/
│   └── OLLAMA_VERIFICATION.md
├── src/
│   ├── main/
│   │   ├── java/com/site/spring_ai_lab/
│   │   │   ├── controller/AiChatController.java
│   │   │   ├── service/AiChatService.java
│   │   │   └── SpringAiLabApplication.java
│   │   └── resources/application.properties
│   └── test/java/com/site/spring_ai_lab/
│       ├── controller/AiChatControllerTest.java
│       ├── service/AiChatServiceTest.java
│       └── SpringAiLabApplicationTests.java
├── pom.xml
└── README.md
```

## 13. Limitations

The application requires a running local Ollama instance and an installed Llama 3.2 model. AI responses may contain inaccuracies and should not be treated as independently verified facts.

## 14. Conclusion

The lab successfully demonstrates standalone Ollama execution, Spring AI integration, automatic configuration, constructor injection, REST API development, request validation and automated testing.

## References

- [Spring AI Reference Documentation](https://docs.spring.io/spring-ai/reference/)
- [Spring AI Ollama Chat](https://docs.spring.io/spring-ai/reference/integrations/models/ollama/chat.html)
- [Ollama](https://ollama.com/)
