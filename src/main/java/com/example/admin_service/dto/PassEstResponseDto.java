package com.example.admin_service.dto;

import java.time.LocalDateTime;

public class PassEstResponseDto {

    private String id;
    private String passId;
    private Long userId;
    private String fromLocation;
    private String toLocation;
    private LocalDateTime createdAt;
    private LocalDateTime expiry;

    public PassEstResponseDto() {
    }

    public PassEstResponseDto(String id, String passId, Long userId, String fromLocation, String toLocation, LocalDateTime createdAt, LocalDateTime expiry) {
        this.id = id;
        this.passId = passId;
        this.userId = userId;
        this.fromLocation = fromLocation;
        this.toLocation = toLocation;
        this.createdAt = createdAt;
        this.expiry = expiry;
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

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getFromLocation() {
        return fromLocation;
    }

    public void setFromLocation(String fromLocation) {
        this.fromLocation = fromLocation;
    }

    public String getToLocation() {
        return toLocation;
    }

    public void setToLocation(String toLocation) {
        this.toLocation = toLocation;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getExpiry() {
        return expiry;
    }

    public void setExpiry(LocalDateTime expiry) {
        this.expiry = expiry;
    }

    public static PassEstResponseDto fromEntity(com.example.admin_service.model.PassEst passEst) {
        if (passEst == null) {
            return null;
        }
        return new PassEstResponseDto(
                passEst.getId(),
                passEst.getPassId(),
                passEst.getUserId(),
                passEst.getFromLocation(),
                passEst.getToLocation(),
                passEst.getCreatedAt(),
                passEst.getExpiry());
    }
}