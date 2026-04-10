package com.automotive.ai.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import lombok.extern.slf4j.Slf4j;
import okhttp3.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/**
 * GeminiClient — wraps Google Gemini REST API calls.
 * Uses OkHttp for HTTP — no Google SDK dependency needed.
 */
@Slf4j
@Component
public class GeminiClient {

    
    private String apiKey ="AIzaSyBdo8SF1SeDI7upuZ59ndiROYFIgsm1Y5k";

    
    private String model = "gemini-2.5-flash";

    
    private String apiBaseUrl = "https://generativelanguage.googleapis.com/v1beta/models";

    private final OkHttpClient httpClient = new OkHttpClient.Builder()
        .connectTimeout(60, TimeUnit.SECONDS)
        .readTimeout(120, TimeUnit.SECONDS)
        .writeTimeout(60, TimeUnit.SECONDS)
        .build();

    private final ObjectMapper objectMapper = new ObjectMapper();
    private static final MediaType JSON = MediaType.get("application/json; charset=utf-8");

    /**
     * Send a prompt to Gemini and return the text response.
     * Temperature = 0 for deterministic output.
     */
    public String generateContent(String prompt) {
        try {
            String url = apiBaseUrl + "/" + model + ":generateContent?key=" + apiKey;

            // Build request body
            ObjectNode requestBody = objectMapper.createObjectNode();

            // contents array
            ArrayNode contents = objectMapper.createArrayNode();
            ObjectNode contentObj = objectMapper.createObjectNode();
            ArrayNode parts = objectMapper.createArrayNode();
            ObjectNode part = objectMapper.createObjectNode();
            part.put("text", prompt);
            parts.add(part);
            contentObj.set("parts", parts);
            contents.add(contentObj);
            requestBody.set("contents", contents);

            // generationConfig
            ObjectNode genConfig = objectMapper.createObjectNode();
            genConfig.put("temperature", 0);
            requestBody.set("generationConfig", genConfig);

            String bodyStr = objectMapper.writeValueAsString(requestBody);
            RequestBody body = RequestBody.create(bodyStr, JSON);

            Request request = new Request.Builder()
                .url(url)
                .post(body)
                .build();

            try (Response response = httpClient.newCall(request).execute()) {
                if (!response.isSuccessful()) {
                    String errBody = response.body() != null ? response.body().string() : "no body";
                    throw new RuntimeException(
                        "Gemini API error " + response.code() + ": " + errBody);
                }

                String responseBody = response.body().string();
                JsonNode jsonResponse = objectMapper.readTree(responseBody);

                // Extract text from candidates[0].content.parts[0].text
                JsonNode text = jsonResponse
                    .path("candidates").get(0)
                    .path("content")
                    .path("parts").get(0)
                    .path("text");

                if (text.isMissingNode()) {
                    throw new RuntimeException("Unexpected Gemini response: " + responseBody);
                }

                return text.asText();
            }

        } catch (IOException e) {
            throw new RuntimeException("Gemini API call failed: " + e.getMessage(), e);
        }
    }
}
