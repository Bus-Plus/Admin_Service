package com.example.admin_service.dto;

import java.util.List;

public class RenewRequestPageResponseDto {

    private List<RenewRequestResponseDto> renewRequests;
    private int currentPage;
    private int numberOfPages;
    private long totalItems;
    private int pageSize;

    public RenewRequestPageResponseDto() {
    }

    public RenewRequestPageResponseDto(List<RenewRequestResponseDto> renewRequests,
            int currentPage,
            int numberOfPages,
            long totalItems,
            int pageSize) {
        this.renewRequests = renewRequests;
        this.currentPage = currentPage;
        this.numberOfPages = numberOfPages;
        this.totalItems = totalItems;
        this.pageSize = pageSize;
    }

    public List<RenewRequestResponseDto> getRenewRequests() {
        return renewRequests;
    }

    public void setRenewRequests(List<RenewRequestResponseDto> renewRequests) {
        this.renewRequests = renewRequests;
    }

    public int getCurrentPage() {
        return currentPage;
    }

    public void setCurrentPage(int currentPage) {
        this.currentPage = currentPage;
    }

    public int getNumberOfPages() {
        return numberOfPages;
    }

    public void setNumberOfPages(int numberOfPages) {
        this.numberOfPages = numberOfPages;
    }

    public long getTotalItems() {
        return totalItems;
    }

    public void setTotalItems(long totalItems) {
        this.totalItems = totalItems;
    }

    public int getPageSize() {
        return pageSize;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }
}
