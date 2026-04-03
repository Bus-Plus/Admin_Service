package com.example.admin_service.dto;

import com.example.admin_service.model.RenewRequestStatus;

public class RenewRequestResponseDto {

    private String id;
    private String passId;
    private String passTypeName;
    private RenewRequestStatus status;

    public RenewRequestResponseDto() {
    }

    public RenewRequestResponseDto(String id, String passId, String passTypeName, RenewRequestStatus status) {
        this.id = id;
        this.passId = passId;
        this.passTypeName = passTypeName;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public RenewRequestStatus getStatus() {
        return status;
    }

    public void setStatus(RenewRequestStatus status) {
        this.status = status;
    }
}
