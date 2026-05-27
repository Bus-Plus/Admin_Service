package com.example.admin_service.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.example.admin_service.dto.RenewRequestRequestDto;
import com.example.admin_service.model.RenewRequest;
import com.example.admin_service.model.RenewRequestStatus;

public interface IRenewRequestService {
    List<RenewRequest> getAll();
    Page<RenewRequest> getAll(RenewRequestStatus status, Pageable pageable);
    RenewRequest getById(String id);
    RenewRequest createFromDto(RenewRequestRequestDto dto);
    RenewRequest approve(String id);
    RenewRequest reject(String id);
}
