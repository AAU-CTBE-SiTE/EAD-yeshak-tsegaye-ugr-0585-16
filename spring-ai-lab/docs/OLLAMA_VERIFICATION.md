# Standalone Ollama Model Verification

## Objective
Run and test a local AI model independently of Spring Boot.

## Environment
- Operating System: Windows 11
- Ollama Client: 0.40.21
- Model: llama3.2:latest
- Model Size: 2.0 GB
- Ollama API Port: 11434

## Test 1: Verify installed models

Command:
ollama list

Result:
llama3.2:latest is installed.

## Test 2: Independent AI inference

Command:
ollama run llama3.2 "What is Spring AI? Explain it in two sentences."

Result:
The model successfully generated a natural-language response
without requiring a Spring Boot application.

## Test 3: Verify Ollama HTTP API

Command:
Invoke-RestMethod "http://localhost:11434/api/tags"

Result:
The API successfully returned the installed llama3.2 model.

## Conclusion
Ollama is operational and ready for Spring AI integration.
All three standalone verification tests passed.
