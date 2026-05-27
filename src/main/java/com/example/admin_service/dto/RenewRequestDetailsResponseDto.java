package com.example.admin_service.dto;

import com.example.admin_service.model.RenewRequestStatus;

public class RenewRequestDetailsResponseDto {

    private String id;
    private String passTypeName;
    private RenewRequestStatus status;
    private PassEstResponseDto pass;
    private UserResponseDto user;

    public RenewRequestDetailsResponseDto() {
    }

    public RenewRequestDetailsResponseDto(String id, String passTypeName, RenewRequestStatus status,
            PassEstResponseDto pass, UserResponseDto user) {
        this.id = id;
        this.passTypeName = passTypeName;
        this.status = status;
        this.pass = pass;
        this.user = user;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPassTypeName() {
        return passTypeName;
    }

    public void setPassTypeName(String passTypeName) {
        this.passTypeName = passTypeName;
    }

    public RenewRequestStatus getStatus() {
        return status;
    }

    public void setStatus(RenewRequestStatus status) {
        this.status = status;
    }

    public PassEstResponseDto getPass() {
        return pass;
    }

    public void setPass(PassEstResponseDto pass) {
        this.pass = pass;
    }

    public UserResponseDto getUser() {
        return user;
    }

    public void setUser(UserResponseDto user) {
        this.user = user;
    }
}
