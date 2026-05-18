package com.example.saucedemo.services;

import com.example.saucedemo.entities.TenantCase;
import com.example.saucedemo.repositories.TenantCaseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TenantCaseService {

    @Autowired
    private TenantCaseRepository tenantCaseRepository;

    public TenantCase getBrandData(String brandName) {
        return tenantCaseRepository.findByBrandName(brandName)
                .orElseThrow(() -> new RuntimeException("Brand not found: " + brandName));
    }
}
