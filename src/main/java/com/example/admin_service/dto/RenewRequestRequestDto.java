package com.example.admin_service.dto;

public class RenewRequestRequestDto {

    private String passId;
    private String passTypeName;

    public RenewRequestRequestDto() {
    }

    public String getPassId() {
        return passId;
    }

    public void setPassId(String passId) {
        this.passId = passId;
    }

    public String getPassTypeName() {
        return passTypeName;
    }

    public void setPassTypeName(String passTypeName) {
        this.passTypeName = passTypeName;
    }
}
