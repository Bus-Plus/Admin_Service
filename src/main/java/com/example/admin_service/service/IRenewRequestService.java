package com.example.admin_service.service;

import java.util.List;

import com.example.admin_service.dto.RenewRequestRequestDto;
import com.example.admin_service.model.RenewRequest;

public interface IRenewRequestService {
    List<RenewRequest> getAll();
    RenewRequest getById(String id);
    RenewRequest createFromDto(RenewRequestRequestDto dto);
    RenewRequest approve(String id);
    RenewRequest reject(String id);
}
