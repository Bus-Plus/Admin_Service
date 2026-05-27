package com.example.admin_service.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.admin_service.dto.ConductorRequestDto;
import com.example.admin_service.model.User;
import com.example.admin_service.repository.UserRepository;

@Service
public class UserService implements IUserService {

    private final UserRepository userRepository;
    private final AuthServiceClient authServiceClient;

    public UserService(UserRepository userRepository, AuthServiceClient authServiceClient) {
        this.userRepository = userRepository;
        this.authServiceClient = authServiceClient;
    }

    @Override
    public List<User> getAll() {
        return userRepository.findAll();
    }

    @Override
    public User getById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
    }

    @Override
    public User getByUserId(String userId) {
        return userRepository.findByUserId(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
    }

    @Override
    public User create(User user, String password) {
        if (user == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "User payload is required");
        }
        if (user.getUserId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "userId is required");
        }
        if (userRepository.existsByUserId(user.getUserId())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "External user_id already exists");
        }
        if (user.getEmail() != null){ 
            if (userRepository.existsByEmail(user.getEmail())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email already exists");
        }}

        String safePassword = (password == null || password.isBlank()) ? generateDefaultPassword(user) : password;
        String roleName = "USER";

        authServiceClient.registerUser(user.getUserId(), user.getEmail(), safePassword, roleName);
        User saved = userRepository.save(user);

        return saved;
    }

    @Override
    public void createConductor(ConductorRequestDto request) {
        if (request == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Request body is required");
        }
        String busNumber = request.getBusNumber();
        if (busNumber == null || busNumber.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "busNumber is required");
        }
        if (!busNumber.matches("\\d{4}")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "busNumber must be exactly 4 digits");
        }
        if (userRepository.existsByUserId(busNumber)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Conductor with this bus number already exists");
        }

        authServiceClient.registerUser(busNumber, null, "1234", "CONDUCTOR");
    }

    private String generateDefaultPassword(User user) {
        String name = user.getName();
        if (name == null || name.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Name is required to generate default password");
        }

        if (user.getDob() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Date of birth is required to generate default password");
        }

        String[] words = name.trim().split("\\s+");
        StringBuilder prefix = new StringBuilder();
        for (int i = 0; i < Math.min(4, words.length); i++) {
            if (!words[i].isBlank()) {
                prefix.append(Character.toUpperCase(words[i].charAt(0)));
            }
        }

        if (prefix.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cannot generate password from empty name");
        }

        int year = user.getDob().getYear();
        return prefix.toString() + "@" + year;
    }
}