package com.example.admin_service.controller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.admin_service.security.JwtTokenProvider;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JwtTokenProvider tokenProvider;

    public AuthController(JwtTokenProvider tokenProvider) {
        this.tokenProvider = tokenProvider;
    }

    @PostMapping("/validate")
    public ResponseEntity<Map<String, Object>> validateToken(@RequestBody TokenRequest tokenRequest) {
        if (!tokenProvider.validateToken(tokenRequest.token())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(Map.of("error", "Expired or invalid token"));
        }

        String role = tokenProvider.getRole(tokenRequest.token());
        boolean allowed = "ADMIN".equalsIgnoreCase(role) || "SUPER_ADMIN".equalsIgnoreCase(role) || "SUPERADMIN".equalsIgnoreCase(role);

        if (!allowed) {
            return ResponseEntity.status(403).body(Map.of("error", "Role not authorized"));
        }

        return ResponseEntity.ok(Map.of("status", "token valid", "role", role));
    }

    public record TokenRequest(String token) {
    }
}
