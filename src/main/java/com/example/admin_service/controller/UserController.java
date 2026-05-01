package com.example.admin_service.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.admin_service.dto.ConductorRequestDto;
import com.example.admin_service.dto.UserRequestDto;
import com.example.admin_service.dto.UserResponseDto;
import com.example.admin_service.model.User;
import com.example.admin_service.service.IUserService;

@RestController
@RequestMapping("/users")
public class UserController {

    private final IUserService userService;

    public UserController(IUserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<UserResponseDto> getAll() {
        return userService.getAll().stream()
                .map(UserResponseDto::fromEntity)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(UserResponseDto.fromEntity(userService.getById(id)));
    }

    @GetMapping("/userid/{userId}")
    public ResponseEntity<UserResponseDto> getByUserId(@PathVariable String userId) {
        return ResponseEntity.ok(UserResponseDto.fromEntity(userService.getByUserId(userId)));
    }

    @PostMapping
    public ResponseEntity<UserResponseDto> create(@RequestBody UserRequestDto request) {
        User user = request.toEntity();
        String password = request.resolvePassword();
        User created = userService.create(user, password);
        return ResponseEntity.status(HttpStatus.CREATED).body(UserResponseDto.fromEntity(created));
    }

    @PostMapping("/conductors")
    public ResponseEntity<Void> createConductor(@RequestBody ConductorRequestDto request) {
        userService.createConductor(request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

}

