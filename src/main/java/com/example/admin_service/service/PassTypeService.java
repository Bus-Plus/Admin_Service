package com.example.admin_service.service;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.admin_service.model.PassType;
import com.example.admin_service.repository.PassTypeRepository;

@Service
public class PassTypeService implements IPassTypeService {

    private final PassTypeRepository passTypeRepository;

    public PassTypeService(PassTypeRepository passTypeRepository) {
        this.passTypeRepository = passTypeRepository;
    }

    @Override
    public List<PassType> getAll() {
        return passTypeRepository.findAll();
    }

    @Override
    public PassType getById(String id) {
        return passTypeRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "PassType not found"));
    }

    @Override
    public PassType create(String passTypeValue) {
        String cleaned = passTypeValue == null ? "" : passTypeValue.trim();
        if (cleaned.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "passType is required");
        }

        if (passTypeRepository.existsByPassType(cleaned)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Pass type already exists");
        }

        PassType passType = new PassType(UUID.randomUUID().toString(), cleaned);
        return passTypeRepository.save(passType);
    }
}
  // public Integer getPassType() {
    //     return passType;
    // }

    // public void setPassType(Integer passType) {
    //     this.passType = passType;
    // }