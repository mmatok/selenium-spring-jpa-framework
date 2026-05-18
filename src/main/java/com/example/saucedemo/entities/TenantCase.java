package com.example.saucedemo.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "tenant_case")
public class TenantCase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "brand_name")
    private String brandName;

    @Column(name = "brand_url")
    private String brandUrl;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "crm_user_id")
    private User crmUser;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBrandName() {
        return brandName;
    }

    public void setBrandName(String brandName) {
        this.brandName = brandName;
    }

    public String getBrandUrl() {
        return brandUrl;
    }

    public void setBrandUrl(String brandUrl) {
        this.brandUrl = brandUrl;
    }

    public User getCrmUser() {
        return crmUser;
    }

    public void setCrmUser(User crmUser) {
        this.crmUser = crmUser;
    }
}