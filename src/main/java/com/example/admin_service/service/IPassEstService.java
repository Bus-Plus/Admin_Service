package com.example.admin_service.service;

import java.time.LocalDateTime;
import java.util.List;

import com.example.admin_service.dto.PassEstRequestDto;
import com.example.admin_service.model.PassEst;

public interface IPassEstService {
    List<PassEst> getAll();

    PassEst getById(String id);

    LocalDateTime computeExpiry(String passTypeName);

    PassEst createFromDto(PassEstRequestDto dto);

    PassEst updateFromDto(String id, PassEstRequestDto dto);

    PassEst create(PassEst passEst);

    PassEst update(String id, PassEst update);

    PassEst renewExpiry(String id, String passTypeName);

    PassEst renewExpiryById(String id);

    void delete(String id);
}
