package ai.provider;

import ai.LLMProvider;
import ai.dto.LLMResponse;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class GeminiProvider implements LLMProvider {

    private final String apiKey;
    private final String model;
    private final HttpClient client;
    private final ObjectMapper mapper = new ObjectMapper();

    public GeminiProvider() {
        this.apiKey = System.getProperty("gemini.api.key");
        this.model = System.getProperty("gemini.model", "gemini-1.5-flash");

        this.client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();
    }

    @Override
    public LLMResponse call(String prompt) throws Exception {

        long start = System.currentTimeMillis();

        String endpoint =
                "https://generativelanguage.googleapis.com/v1/models/"
                        + model + ":generateContent?key=" + apiKey;

        String requestBody = buildRequestBody(prompt);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(endpoint))
                .header("Content-Type", "application/json")
                .timeout(Duration.ofSeconds(30))
                .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                .build();

        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new RuntimeException(
                    "Gemini API failed: " + response.statusCode() + " -> " + response.body()
            );
        }

        String summary = extractText(response.body());

        long latency = System.currentTimeMillis() - start;

        return new LLMResponse(summary, 0.0, latency);
    }

    private String buildRequestBody(String prompt) {

        return """
            {
              "contents": [
                {
                  "parts": [
                    { "text": "%s" }
                  ]
                }
              ]
            }
            """.formatted(escapeJson(prompt));
    }

    private String extractText(String responseBody) throws Exception {

        JsonNode root = mapper.readTree(responseBody);

        return root
                .path("candidates")
                .get(0)
                .path("content")
                .path("parts")
                .get(0)
                .path("text")
                .asText();
    }

    private String escapeJson(String input) {
        return input.replace("\"", "\\\"");
    }
}