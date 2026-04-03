package com.example.admin_service.service;

import java.util.List;

import com.example.admin_service.model.PassType;

public interface IPassTypeService {
    List<PassType> getAll();

    PassType getById(String id);

    PassType create(String passTypeValue);
}
