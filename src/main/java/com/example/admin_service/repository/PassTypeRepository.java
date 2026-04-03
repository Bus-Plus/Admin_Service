package com.example.admin_service.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.admin_service.model.PassType;

@Repository
public interface PassTypeRepository extends JpaRepository<PassType, String> {
    Optional<PassType> findByPassType(String passType);

    boolean existsByPassType(String passType);
}
