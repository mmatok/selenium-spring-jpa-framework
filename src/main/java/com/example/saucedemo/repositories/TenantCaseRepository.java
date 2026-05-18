package com.example.saucedemo.repositories;

import com.example.saucedemo.entities.TenantCase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface TenantCaseRepository extends JpaRepository<TenantCase, Long> {
    Optional<TenantCase> findByBrandName(String brandName);
}