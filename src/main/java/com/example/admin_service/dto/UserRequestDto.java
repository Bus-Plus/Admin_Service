package com.example.admin_service.dto;

import java.time.LocalDate;

import com.example.admin_service.model.User;

public class UserRequestDto {

    private String userId;
    private String name;
    private String email;
    private String mobile;
    private LocalDate dob;
    private String password;

    public UserRequestDto() {
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String resolvePassword() {
        if (password != null && !password.isBlank()) {
            return password;
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name is required to generate default password");
        }
        if (dob == null) {
            throw new IllegalArgumentException("Date of birth is required to generate default password");
        }

        // use first 4 characters of full name (excluding spaces) in uppercase
        String cleaned = name.replaceAll("\\s+", "");
        if (cleaned.length() < 1) {
            throw new IllegalArgumentException("Cannot derive password from name");
        }

        String prefix = cleaned.length() <= 4 ? cleaned.toUpperCase() : cleaned.substring(0, 4).toUpperCase();

        return prefix + "@" + dob.getYear();
    }

    public User toEntity() {
        User user = new User();
        user.setUserId(this.userId);
        user.setName(this.name);
        user.setEmail(this.email);
        user.setMobile(this.mobile);
        user.setDob(this.dob);
        return user;
    }
}