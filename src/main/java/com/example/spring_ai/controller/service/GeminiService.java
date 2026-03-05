package com.example.spring_ai.controller.service;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class GeminiService {

    private final Client client;

    private static final String MODEL = "gemini-2.5-flash";

    public GeminiService(@Value("${gemini.api.key}") String apiKey) {
        this.client = Client.builder()
                .apiKey(apiKey)
                .build();
    }

    public String generate(String prompt) {

        GenerateContentResponse response =
                client.models.generateContent(
                        MODEL,
                        prompt,
                        null);

        return response.text();
    }
}