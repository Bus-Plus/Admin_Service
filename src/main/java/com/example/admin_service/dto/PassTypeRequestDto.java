package com.example.admin_service.dto;

public class PassTypeRequestDto {

    private String passType;

    public PassTypeRequestDto() {
    }

    public PassTypeRequestDto(String passType) {
        this.passType = passType;
    }

    public String getPassType() {
        return passType;
    }

    public void setPassType(String passType) {
        this.passType = passType;
    }
}
