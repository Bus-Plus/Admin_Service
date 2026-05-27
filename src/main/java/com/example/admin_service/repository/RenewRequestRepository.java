package com.example.admin_service.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.admin_service.model.RenewRequest;
import com.example.admin_service.model.RenewRequestStatus;

@Repository
public interface RenewRequestRepository extends JpaRepository<RenewRequest, String> {
    boolean existsByPassIdAndStatus(String passId, RenewRequestStatus status);
    Page<RenewRequest> findByStatus(RenewRequestStatus status, Pageable pageable);
}
