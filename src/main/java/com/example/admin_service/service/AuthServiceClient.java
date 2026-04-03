package com.example.admin_service.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;

@Component
public class AuthServiceClient {

    private final RestTemplate restTemplate;
    private final String authBaseUrl;

    public AuthServiceClient(RestTemplate restTemplate,
                             @Value("${services.auth.base-url}") String authBaseUrl) {
        this.restTemplate = restTemplate;
        this.authBaseUrl = authBaseUrl;
    }

    public void registerUser(String username,
                             String email,
                             String password,
                             String roleName) {

        String url = authBaseUrl.endsWith("/") ? authBaseUrl + "auth/register" : authBaseUrl + "/auth/register";

        Map<String, Object> payload = new HashMap<>();
        payload.put("username", username);
        payload.put("email", email);
        payload.put("password", password);
        payload.put("roleName", roleName);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(payload, headers);

        try {
            restTemplate.postForEntity(url, request, Void.class);
        } catch (HttpStatusCodeException e) {
            String msg = String.format("Auth service registration failed: %s", e.getResponseBodyAsString());
            throw new ResponseStatusException(e.getStatusCode(), msg, e);
        } catch (RestClientException e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Failed to call auth service", e);
        }
    }
}
