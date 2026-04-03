package com.example.admin_service.dto;

public class PassTypeResponseDto {

    private String id;
    private String passType;

    public PassTypeResponseDto() {
    }

    public PassTypeResponseDto(String id, String passType) {
        this.id = id;
        this.passType = passType;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPassType() {
        return passType;
    }

    public void setPassType(String passType) {
        this.passType = passType;
    }
}
