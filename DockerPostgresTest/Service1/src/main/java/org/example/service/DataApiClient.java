package org.example.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class DataApiClient {

    private final RestTemplate restTemplate;
    private final String dataApiUrl;
    private final String internalToken;

    public DataApiClient(
            RestTemplate restTemplate,
            @Value("${data-api.url}") String dataApiUrl,
            @Value("${internal.token}") String internalToken
    ) {
        this.restTemplate = restTemplate;
        this.dataApiUrl = dataApiUrl;
        this.internalToken = internalToken;
    }

    public String transform(String text) {
        // Тело запроса
        Map<String, String> body = Map.of("text", text);

        // Заголовки
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("X-Internal-Token", internalToken);

        HttpEntity<Map<String, String>> request = new HttpEntity<>(body, headers);

        // HTTP POST
        ResponseEntity<Map> response = restTemplate.postForEntity(
                dataApiUrl + "/api/transform",
                request,
                Map.class
        );

        // Получаем результат
        return (String) response.getBody().get("result");
    }
}