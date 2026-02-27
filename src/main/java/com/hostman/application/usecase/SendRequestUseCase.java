package com.hostman.application.usecase;

import com.hostman.core.entity.HttpRequest;
import com.hostman.core.service.IRequestHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.HashMap;
import java.util.Map;

@Service
public class SendRequestUseCase {

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private IRequestHistoryService historyService;

    public Object execute(HttpRequest requestData) {
        historyService.save(requestData);
        HttpHeaders headers = new HttpHeaders();
        headers.set("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36");
        headers.set("Accept", "application/json, text/plain, */*");
        headers.set("Accept-Language", "en-US,en;q=0.9");
        if (requestData.getHeaders() != null) {
            requestData.getHeaders().forEach((key, value) -> {
                if (key != null && !key.trim().isEmpty()) {
                    headers.set(key, value);
                }
            });
        }

        if (!headers.containsKey(HttpHeaders.CONTENT_TYPE)) {
            headers.set(HttpHeaders.CONTENT_TYPE, "application/json");
        }

        String bodyContent = (requestData.getBody() == null) ? "" : requestData.getBody();
        HttpEntity<String> entity = new HttpEntity<>(bodyContent, headers);

        try {

            HttpMethod method = HttpMethod.valueOf(requestData.getMethod().toUpperCase());
            ResponseEntity<Object> response = restTemplate.exchange(
                    requestData.getUrl(),
                    method,
                    entity,
                    Object.class
            );

            return response.getBody();

        } catch (Exception e) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "Error en el servidor remoto o en la petición");
            errorResponse.put("detalle", e.getMessage());
            return errorResponse;
        }
    }
}