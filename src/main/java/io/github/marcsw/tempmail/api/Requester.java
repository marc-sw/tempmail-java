package io.github.marcsw.tempmail.api;

import io.github.marcsw.tempmail.Config;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.List;
import java.util.logging.Logger;

public class Requester {

    private final Logger logger;
    private final String apiUrl;
    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;
    private final List<Integer> validStatusCodes;
    private String authToken;

    public Requester(Config config) {
        this.apiUrl = config.apiUrl();
        this.authToken = config.authToken();
        this.httpClient = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(8)).build();
        this.objectMapper = new ObjectMapper();
        this.validStatusCodes = config.validStatusCodes();
        this.logger = Logger.getLogger(Requester.class.getName());
        this.logger.setLevel(config.logLevel());
    }

    private String request(String endpoint, String method, HttpRequest.BodyPublisher bodyPublisher) {
        HttpRequest.Builder builder = HttpRequest.newBuilder()
                .uri(URI.create(apiUrl + endpoint))
                .method(method, bodyPublisher)
                .header("Content-Type", "application/json")
                .header("Accept", "application/json");

        if (authToken != null) {
            builder.header("Authorization", "Bearer " + authToken);
        }

        HttpRequest request = builder.build();

        HttpResponse<String> response;

        try {
            response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }

        if (!validStatusCodes.contains(response.statusCode())) {
            throw new RuntimeException("failed to request %s %s with message: %s"
                    .formatted(request.method(), request.uri(), response.body()));
        }
        logger.info("%s %s: %s".formatted(request.method(), request.uri(), response.body()));
        return response.body();
    }

    public <T> T request(String endpoint, String method, Object body, Class<T> responseType) {
        String response = request(endpoint, method, HttpRequest.BodyPublishers
                .ofByteArray(objectMapper.writeValueAsBytes(body)));
        return objectMapper.readValue(response, responseType);
    }

    public <T> T request(String endpoint, String method, Class<T> responseType) {
        String response = request(endpoint, method, HttpRequest.BodyPublishers.noBody());
        return objectMapper.readValue(response, responseType);
    }

    public String getAuthToken() {
        return authToken;
    }

    public void setAuthToken(String authToken) {
        this.authToken = authToken;
    }
}
