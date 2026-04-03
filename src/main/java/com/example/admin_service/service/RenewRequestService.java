package com.example.admin_service.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.admin_service.dto.RenewRequestRequestDto;
import com.example.admin_service.model.PassEst;
import com.example.admin_service.model.RenewRequest;
import com.example.admin_service.model.RenewRequestStatus;
import com.example.admin_service.repository.PassEstRepository;
import com.example.admin_service.repository.PassTypeRepository;
import com.example.admin_service.repository.RenewRequestRepository;

@Service
public class RenewRequestService implements IRenewRequestService {

    private final RenewRequestRepository renewRequestRepository;
    private final PassEstRepository passEstRepository;
    private final PassTypeRepository passTypeRepository;
    private final IPassEstService passEstService;

    public RenewRequestService(RenewRequestRepository renewRequestRepository,
            PassEstRepository passEstRepository,
            PassTypeRepository passTypeRepository,
            IPassEstService passEstService) {
        this.renewRequestRepository = renewRequestRepository;
        this.passEstRepository = passEstRepository;
        this.passTypeRepository = passTypeRepository;
        this.passEstService = passEstService;
    }

    @Override
    public List<RenewRequest> getAll() {
        return renewRequestRepository.findAll();
    }

    @Override
    public RenewRequest getById(String id) {
        return renewRequestRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Renew request not found"));
    }

    @Override
    public RenewRequest createFromDto(RenewRequestRequestDto dto) {
        if (dto == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Renew request payload is required");
        }

        String passId = dto.getPassId();
        if (passId == null || passId.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "passId is required");
        }

        String passTypeName = dto.getPassTypeName();
        if (passTypeName == null || passTypeName.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "passTypeName is required");
        }

        if (!passTypeRepository.existsByPassType(passTypeName)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Pass type does not exist");
        }

        PassEst existingPass = passEstRepository.findById(passId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pass not found"));

        if (renewRequestRepository.existsByPassIdAndStatus(passId, RenewRequestStatus.WAITING)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "A renewal request is already waiting for approval");
        }

        validateRenewalWindow(existingPass, passTypeName);

        RenewRequest request = new RenewRequest();
        request.setId(UUID.randomUUID().toString());
        request.setPassId(passId);
        request.setPassTypeName(passTypeName);
        request.setStatus(RenewRequestStatus.WAITING);

        return renewRequestRepository.save(request);
    }

    @Override
    public RenewRequest approve(String id) {
        RenewRequest request = getById(id);
        if (request.getStatus() != RenewRequestStatus.WAITING) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Renew request has already been processed");
        }

        PassEst pass = passEstRepository.findById(request.getPassId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pass not found"));

        validateRenewalWindow(pass, request.getPassTypeName());

        passEstService.renewExpiry(pass.getId(), request.getPassTypeName());
        request.setStatus(RenewRequestStatus.APPROVED);
        return renewRequestRepository.save(request);
    }

    @Override
    public RenewRequest reject(String id) {
        RenewRequest request = getById(id);
        if (request.getStatus() != RenewRequestStatus.WAITING) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Renew request has already been processed");
        }

        request.setStatus(RenewRequestStatus.REJECTED);
        return renewRequestRepository.save(request);
    }

    private void validateRenewalWindow(PassEst existingPass, String passTypeName) {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime expiry = existingPass.getExpiry();

        if (!expiryIsRenewable(expiry, now)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Renewal not allowed before 15 days to current expiry");
        }
    }

    private boolean expiryIsRenewable(LocalDateTime expiry, LocalDateTime now) {
        return expiry == null || !expiry.isAfter(now) || !expiry.isAfter(now.plusDays(15));
    }
}
