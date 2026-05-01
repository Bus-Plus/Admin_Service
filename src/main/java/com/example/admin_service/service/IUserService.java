package com.example.admin_service.service;

import java.util.List;

import com.example.admin_service.dto.ConductorRequestDto;
import com.example.admin_service.model.User;

public interface IUserService {
    List<User> getAll();
    User getById(Long id);
    User getByUserId(String userId);
    User create(User user, String password);
    void createConductor(ConductorRequestDto request);
}
