package com.example.admin_service.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.admin_service.dto.RenewRequestRequestDto;
import com.example.admin_service.dto.RenewRequestResponseDto;
import com.example.admin_service.model.RenewRequest;
import com.example.admin_service.service.IRenewRequestService;

@RestController
@RequestMapping("/renew-requests")
public class RenewRequestController {

    private final IRenewRequestService renewRequestService;

    public RenewRequestController(IRenewRequestService renewRequestService) {
        this.renewRequestService = renewRequestService;
    }

    @GetMapping
    public List<RenewRequestResponseDto> getAll() {
        return renewRequestService.getAll().stream().map(this::toDto).toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<RenewRequestResponseDto> getById(@PathVariable String id) {
        return ResponseEntity.ok(toDto(renewRequestService.getById(id)));
    }

    @PostMapping
    public ResponseEntity<RenewRequestResponseDto> create(@RequestBody RenewRequestRequestDto request) {
        RenewRequest saved = renewRequestService.createFromDto(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(toDto(saved));
    }

    @PostMapping("/{id}/approve")
    public ResponseEntity<RenewRequestResponseDto> approve(@PathVariable String id) {
        RenewRequest approved = renewRequestService.approve(id);
        return ResponseEntity.ok(toDto(approved));
    }

    @PostMapping("/{id}/reject")
    public ResponseEntity<RenewRequestResponseDto> reject(@PathVariable String id) {
        RenewRequest rejected = renewRequestService.reject(id);
        return ResponseEntity.ok(toDto(rejected));
    }

    private RenewRequestResponseDto toDto(RenewRequest request) {
        return new RenewRequestResponseDto(
                request.getId(),
                request.getPassId(),
                request.getPassTypeName(),
                request.getStatus());
    }
}
