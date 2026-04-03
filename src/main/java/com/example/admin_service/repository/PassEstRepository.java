package com.example.admin_service.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.admin_service.model.PassEst;

@Repository
public interface PassEstRepository extends JpaRepository<PassEst, String> {
    Optional<PassEst> findByPassId(String passId);
    boolean existsByPassId(String passId);
}
