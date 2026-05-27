package com.example.admin_service.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.admin_service.dto.PassEstResponseDto;
import com.example.admin_service.dto.RenewRequestDetailsResponseDto;
import com.example.admin_service.dto.RenewRequestPageResponseDto;
import com.example.admin_service.dto.RenewRequestRequestDto;
import com.example.admin_service.dto.RenewRequestResponseDto;
import com.example.admin_service.dto.UserResponseDto;
import com.example.admin_service.model.PassEst;
import com.example.admin_service.model.RenewRequest;
import com.example.admin_service.model.RenewRequestStatus;
import com.example.admin_service.model.User;
import com.example.admin_service.service.IPassEstService;
import com.example.admin_service.service.IRenewRequestService;
import com.example.admin_service.service.IUserService;

@RestController
@RequestMapping("/renew-requests")
public class RenewRequestController {

    private final IRenewRequestService renewRequestService;
    private final IPassEstService passEstService;
    private final IUserService userService;

    public RenewRequestController(IRenewRequestService renewRequestService,
            IPassEstService passEstService,
            IUserService userService) {
        this.renewRequestService = renewRequestService;
        this.passEstService = passEstService;
        this.userService = userService;
    }

  

    @GetMapping("/{id}")
    public ResponseEntity<RenewRequestDetailsResponseDto> getById(@PathVariable String id) {
        RenewRequest request = renewRequestService.getById(id);
        PassEst pass = passEstService.getById(request.getPassId());
        User user = userService.getById(pass.getUserId());

        return ResponseEntity.ok(toDetailsDto(request, pass, user));
    }

    @GetMapping
    public RenewRequestPageResponseDto getAll(
            @RequestParam(name = "status", required = false) String status,
            @RequestParam(name = "page", required = false) Integer page,
            @RequestParam(name = "limit", required = false) Integer limit) {

        RenewRequestStatus requestStatus = RenewRequestStatus.WAITING;
        if (status != null && !status.isBlank()) {
            try {
                requestStatus = RenewRequestStatus.valueOf(status.trim().toUpperCase());
            } catch (IllegalArgumentException ignored) {
                requestStatus = RenewRequestStatus.WAITING;
            }
        }

        int currentPage = page == null || page < 1 ? 1 : page;
        int pageSize = limit == null || limit < 1 || limit > 100 ? 10 : limit;

        Pageable pageable = PageRequest.of(currentPage - 1, pageSize);
        Page<RenewRequest> pageResult = renewRequestService.getAll(requestStatus, pageable);

        List<RenewRequestResponseDto> responseDtos = pageResult.getContent().stream().map(this::toDto).toList();
        return new RenewRequestPageResponseDto(responseDtos, currentPage, pageResult.getTotalPages(),
                pageResult.getTotalElements(), pageSize);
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

    private RenewRequestDetailsResponseDto toDetailsDto(RenewRequest request, PassEst pass, User user) {
        return new RenewRequestDetailsResponseDto(
                request.getId(),
                request.getPassTypeName(),
                request.getStatus(),
                PassEstResponseDto.fromEntity(pass),
                UserResponseDto.fromEntity(user));
    }
}
