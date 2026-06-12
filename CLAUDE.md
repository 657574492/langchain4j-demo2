# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

A Spring Boot 3.2 / Java 17 demo project integrating LangChain4j (1.0.0-beta4 via BOM 1.15.1) with OpenAI-compatible APIs. Uses the `langchain4j-open-ai-spring-boot-starter` for auto-configuration.

## Build & Test Commands

```bash
# Build the project (uses Maven Wrapper)
./mvnw clean compile

# Run all tests
./mvnw test

# Run a single test class
./mvnw test -Dtest=LLMTest

# Run a single test method
./mvnw test -Dtest=LLMTest#helloWorld

# Package as JAR
./mvnw clean package

# Run the Spring Boot application
./mvnw spring-boot:run
```

## Architecture

- **`LangChain4jDemo2Application`** — Spring Boot entry point (`@SpringBootApplication`), no custom beans yet.
- **`LLMTest`** — JUnit 5 integration test (`@SpringBootTest`) demonstrating direct `OpenAiChatModel` builder usage alongside the Spring-managed auto-configuration.
- **`application.yml`** — Configures the langchain4j OpenAI chat model (`base-url`, `api-key`, `model-name`, request/response logging). The test currently constructs its own model instance rather than injecting the auto-configured bean.

## Key Dependencies

- **langchain4j-open-ai-spring-boot-starter** — Auto-configures `OpenAiChatModel` from YAML properties under `langchain4j.open-ai.chat-model.*`
- **knife4j** (4.3.0) — API documentation (Swagger UI), no endpoints defined yet.
- **Lombok** — Annotation processor, marked `<optional>`.
- **MyBatis-Plus** — Version declared in properties but not yet added as a dependency; likely planned for future use.
