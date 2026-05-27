package com.example.admin_service.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.server.ResponseStatusException;

import com.example.admin_service.dto.PassEstRequestDto;
import com.example.admin_service.model.PassEst;
import com.example.admin_service.model.PassType;
import com.example.admin_service.repository.PassEstRepository;
import com.example.admin_service.repository.PassTypeRepository;

@Service
public class PassEstService implements IPassEstService {

    private final PassEstRepository passEstRepository;
    private final PassTypeRepository passTypeRepository;
    private final com.example.admin_service.repository.UserRepository userRepository;

    public PassEstService(PassEstRepository passEstRepository, PassTypeRepository passTypeRepository, com.example.admin_service.repository.UserRepository userRepository) {
        this.passEstRepository = passEstRepository;
        this.passTypeRepository = passTypeRepository;
        this.userRepository = userRepository;
    }

    @Override
    public List<PassEst> getAll() {
        return passEstRepository.findAll();
    }

    @Override
    public PassEst getById(String id) {
        return passEstRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pass not found"));
    }

    @Override
    public LocalDateTime computeExpiry(String passTypeName) {
        return addExpiryFrom(LocalDateTime.now(), passTypeName);
    }

    private LocalDateTime addExpiryFrom(LocalDateTime baseDate, String passTypeName) {
        if (passTypeName == null) {
            return baseDate;
        }

        return switch (passTypeName) {
            case "Monthly Season Ticket", "College Student Concession Pass", "Point-to-Point Monthly Pass" -> baseDate.plusMonths(1);
            case "Weekly Pass" -> baseDate.plusDays(7);
            case "Senior Citizen Concession Pass", "Govt. Employee Travel Pass", "All India Service Pass", "Differently-Abled Pass", "Free Student Pass" -> baseDate.plusYears(1);
            default -> baseDate;
        };
    }

    @Override
    public PassEst renewExpiry(String id, String passTypeName) {
        if (id == null || id.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Pass id is required for renewal");
        }
        if (passTypeName == null || passTypeName.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "passTypeName is required for renewal");
        }
        if (!passTypeRepository.existsByPassType(passTypeName)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Pass type does not exist");
        }

        PassEst existing = getById(id);
        if (existing.getPassId() == null || existing.getPassId().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Stored pass record does not contain a valid pass type id");
        }

        PassType storedPassType = passTypeRepository.findById(existing.getPassId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Pass type id '" + existing.getPassId() + "' stored on this pass could not be found"));

        if (!storedPassType.getPassType().equals(passTypeName)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Received passTypeName does not match the pass type stored for this pass");
        }

        LocalDateTime now = LocalDateTime.now();
        LocalDateTime expiry = existing.getExpiry();

        LocalDateTime newExpiry;
        if (expiry == null || !expiry.isAfter(now)) {
            // already expired or expiring now: set from now
            newExpiry = computeExpiry(passTypeName);
        } else if (!expiry.isAfter(now.plusDays(15))) {
            // within 15 days window: extend from current expiry
            newExpiry = addExpiryFrom(expiry, passTypeName);
        } else {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Renewal not allowed before 15 days to current expiry");
        }

        existing.setExpiry(newExpiry);
        return passEstRepository.save(existing);
    }

    @Override
    public PassEst renewExpiryById(String id) {
        PassEst existing = getById(id);
        if (existing.getPassId() == null || existing.getPassId().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Stored pass record does not contain a valid pass type id");
        }

        PassType storedPassType = passTypeRepository.findById(existing.getPassId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Pass type id '" + existing.getPassId() + "' stored on this pass could not be found"));

        return renewExpiry(id, storedPassType.getPassType());
    }

    @Override
    public PassEst createFromDto(PassEstRequestDto dto) {
        if (dto == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Pass payload is required");
        }

        String passTypeName = dto.getPassTypeName();
        if (passTypeName == null || passTypeName.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "passTypeName is required");
        }
        if (!passTypeRepository.existsByPassType(passTypeName)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Pass type does not exist");
        }

        if (dto.getUserId() == null || !userRepository.existsById(dto.getUserId())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "User with id " + dto.getUserId() + " does not exist");
        }

        PassEst passEst = new PassEst();
        passEst.setPassId(dto.getPassId());
        passEst.setUserId(dto.getUserId());
        applyRouteStops(passEst, dto.getFromLocation(), dto.getToLocation(), passTypeName);

        LocalDateTime now = LocalDateTime.now();
        passEst.setCreatedAt(dto.getCreatedAt() == null ? now : dto.getCreatedAt());

        LocalDateTime expectedExpiry = computeExpiry(dto.getPassTypeName());
        if (dto.getExpiry() != null && !dto.getExpiry().isEqual(expectedExpiry)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Expiry date does not match allowed range for pass type");
        }
        passEst.setExpiry(dto.getExpiry() == null ? expectedExpiry : dto.getExpiry());

        return create(passEst);
    }

    private boolean requiresRouteStops(String passTypeName) {
        return "College Student Concession Pass".equals(passTypeName)
                || "Point-to-Point Monthly Pass".equals(passTypeName)
                || "Free Student Pass".equals(passTypeName);
    }

    private void applyRouteStops(PassEst passEst, String fromLocation, String toLocation, String passTypeName) {
        if (requiresRouteStops(passTypeName)) {
            if (!StringUtils.hasText(fromLocation) || !StringUtils.hasText(toLocation)) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "fromLocation and toLocation are required for pass type " + passTypeName);
            }
            String fromTrimmed = fromLocation.trim();
            String toTrimmed = toLocation.trim();
            if (fromTrimmed.equalsIgnoreCase(toTrimmed)) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "fromLocation and toLocation must be different for pass type " + passTypeName);
            }
            passEst.setFromLocation(fromTrimmed);
            passEst.setToLocation(toTrimmed);
        } else {
            passEst.setFromLocation(null);
            passEst.setToLocation(null);
        }
    }

    @Override
    public PassEst updateFromDto(String id, PassEstRequestDto dto) {
        PassEst existing = getById(id);
        existing.setPassId(dto.getPassId());
        existing.setUserId(dto.getUserId());
        applyRouteStops(existing, dto.getFromLocation(), dto.getToLocation(), dto.getPassTypeName());

        existing.setCreatedAt(dto.getCreatedAt() == null ? existing.getCreatedAt() : dto.getCreatedAt());

        LocalDateTime expectedExpiry = computeExpiry(dto.getPassTypeName());
        if (dto.getExpiry() != null && !dto.getExpiry().isEqual(expectedExpiry)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Expiry date does not match allowed range for pass type");
        }
        existing.setExpiry(dto.getExpiry() == null ? expectedExpiry : dto.getExpiry());

        return passEstRepository.save(existing);
    }

    @Override
    public PassEst create(PassEst passEst) {
        if (passEst == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Pass payload is required");
        }

        if (passEst.getId() == null || passEst.getId().isBlank()) {
            passEst.setId(UUID.randomUUID().toString());
        }

        return passEstRepository.save(passEst);
    }

    @Override
    public PassEst update(String id, PassEst update) {
        PassEst existing = getById(id);

        existing.setPassId(update.getPassId());
        existing.setUserId(update.getUserId());
        existing.setFromLocation(update.getFromLocation());
        existing.setToLocation(update.getToLocation());
        existing.setCreatedAt(update.getCreatedAt());
        existing.setExpiry(update.getExpiry());

        return passEstRepository.save(existing);
    }

    @Override
    public void delete(String id) {
        PassEst existing = getById(id);
        passEstRepository.delete(existing);
    }
}
