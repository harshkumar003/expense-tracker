package com.harsh.expensetracker.service;

import com.harsh.expensetracker.dto.GeminiRequest;
import com.harsh.expensetracker.dto.GeminiResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class GeminiService {

    private final RestTemplate restTemplate;

    @Value("${gemini.api.key}")
    private String apiKey;

    private static final String GEMINI_URL =
            "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key=";

    public GeminiService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public String generateSummary(String prompt) {
        try {
            GeminiRequest request = new GeminiRequest(prompt);
            String url = GEMINI_URL + apiKey;

            GeminiResponse response = restTemplate.postForObject(url, request, GeminiResponse.class);

            return response.getCandidates().get(0).getContent().getParts().get(0).getText();
        } catch (Exception e) {
            e.printStackTrace();

            return "AI summary unavailable right now.";
        }
    }
}