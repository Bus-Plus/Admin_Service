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

import com.example.admin_service.dto.PassTypeRequestDto;
import com.example.admin_service.dto.PassTypeResponseDto;
import com.example.admin_service.model.PassType;
import com.example.admin_service.service.IPassTypeService;

@RestController
@RequestMapping("/passtype")
public class PassTypeController {

    private final IPassTypeService passTypeService;

    public PassTypeController(IPassTypeService passTypeService) {
        this.passTypeService = passTypeService;
    }

    @GetMapping
    public List<PassTypeResponseDto> getAllPassTypes() {
        return passTypeService.getAll().stream()
                .map(this::toResponseDto)
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PassTypeResponseDto> getPassTypeById(@PathVariable String id) {
        PassType passType = passTypeService.getById(id);
        return ResponseEntity.ok(toResponseDto(passType));
    }

    @PostMapping
    public ResponseEntity<PassTypeResponseDto> createPassType(@RequestBody PassTypeRequestDto request) {
        PassType created = passTypeService.create(request.getPassType());
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponseDto(created));
    }

    private PassTypeResponseDto toResponseDto(PassType passType) {
        return new PassTypeResponseDto(passType.getId(), passType.getPassType());
    }
}

