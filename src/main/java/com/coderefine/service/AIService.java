package com.coderefine.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AIService {

    @Value("${ai.api.key}")
    private String apiKey;

    @Value("${ai.api.url}")
    private String apiUrl;

    private final WebClient webClient;

    public AIService(WebClient.Builder builder) {
        this.webClient = builder.build();
    }

    public String analyzeCode(String language, String code) {

        String prompt = """
You are a senior software engineer.

1. Review the following %s code.
2. Give improvements line by line.
3. Provide:
   - User Code Quality Score (0-100)
   - AI Optimized Code Quality Score (0-100)
   - Time Complexity of Original Code
   - Time Complexity of Optimized Code
4. Provide an optimized version of the code.
5. Format response clearly with headings.

Code:
%s
""".formatted(language, code);

        // Build request body for OpenRouter (Mistral)
        Map<String, Object> body = new HashMap<>();
        body.put("model", "mistralai/mistral-7b-instruct");

        Map<String, String> message = new HashMap<>();
        message.put("role", "user");
        message.put("content", prompt);

        body.put("messages", List.of(message));

        try {

            Map response = webClient.post()
                    .uri(apiUrl)
                    .header("Authorization", "Bearer " + apiKey)
                    .header("HTTP-Referer", "http://localhost:9040")
                    .header("X-Title", "CodeRefine")
                    .contentType(MediaType.APPLICATION_JSON)
                    .bodyValue(body)
                    .retrieve()
                    .bodyToMono(Map.class)
                    .block();

            if (response == null || !response.containsKey("choices")) {
                return "Error: No response from AI service.";
            }

            List choices = (List) response.get("choices");
            if (choices.isEmpty()) {
                return "Error: AI returned empty result.";
            }

            Map first = (Map) choices.get(0);
            Map msg = (Map) first.get("message");

            return msg.get("content").toString();

        } catch (Exception e) {
            return "AI Service Error: " + e.getMessage();
        }
    }
}
