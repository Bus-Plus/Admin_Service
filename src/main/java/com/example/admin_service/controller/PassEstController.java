package com.example.admin_service.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.admin_service.dto.PassEstRequestDto;
import com.example.admin_service.dto.PassEstResponseDto;
import com.example.admin_service.model.PassEst;
import com.example.admin_service.service.IPassEstService;

@RestController
@RequestMapping("/passes")
public class PassEstController {

    private final IPassEstService passEstService;

    public PassEstController(IPassEstService passEstService) {
        this.passEstService = passEstService;
    }

    @GetMapping
    public List<PassEstResponseDto> getAll() {
        return passEstService.getAll().stream().map(this::toDto).toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PassEstResponseDto> getById(@PathVariable String id) {
        return ResponseEntity.ok(toDto(passEstService.getById(id)));
    }

    @PostMapping
    public ResponseEntity<PassEstResponseDto> create(@RequestBody PassEstRequestDto request) {
        PassEst saved = passEstService.createFromDto(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(toDto(saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PassEstResponseDto> update(@PathVariable String id, @RequestBody PassEstRequestDto request) {
        PassEst updated = passEstService.updateFromDto(id, request);
        return ResponseEntity.ok(toDto(updated));
    }

    @PostMapping("/{id}/renew")
    public ResponseEntity<PassEstResponseDto> renewExpiry(@PathVariable String id, @RequestBody PassEstRequestDto request) {
        PassEst renewed = passEstService.renewExpiry(id, request.getPassTypeName());
        return ResponseEntity.ok(toDto(renewed));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        passEstService.delete(id);
        return ResponseEntity.noContent().build();
    }


    private PassEstResponseDto toDto(PassEst passEst) {
        return new PassEstResponseDto(
                passEst.getId(),
                passEst.getPassId(),
                passEst.getUserId(),
                // passEst.getPassType(),
                passEst.getFromLocation(),
                passEst.getToLocation(),
                passEst.getCreatedAt(),
                passEst.getExpiry());
    }
}
