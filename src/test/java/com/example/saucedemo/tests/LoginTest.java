package com.example.saucedemo.tests;

import com.example.saucedemo.BaseTest;
import com.example.saucedemo.pages.LoginPage;
import com.example.saucedemo.pages.ProductsPage;
import com.example.saucedemo.entities.TenantCase;
import com.example.saucedemo.entities.User;
import com.example.saucedemo.services.TenantCaseService;
import com.example.saucedemo.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Autowired
    private LoginPage loginPage;

    @Autowired
    private ProductsPage productsPage;

    @Autowired
    private TenantCaseService tenantCaseService;

    @Autowired
    private UserRepository userRepository;

    @Test(priority = 1)
    public void testSuccessfulLogin() {
        TenantCase brandData = tenantCaseService.getBrandData("Swag Labs");

        String dbUsername = brandData.getCrmUser().getUsername();
        String dbPassword = brandData.getCrmUser().getPassword();

        loginPage.goTo();
        loginPage.login(dbUsername, dbPassword);

        Assert.assertTrue(productsPage.isTitleDisplayed());
        Assert.assertEquals(productsPage.getTitleText(), "Products");
    }

    @Test(priority = 2)
    public void testFailedLogin() {
        // Fetching locked user directly via UserRepository because locked users are not mapped to a TenantCase brand
        User lockedUser = userRepository.findFirstByAccountStatus("locked")
                .orElseThrow(() -> new RuntimeException("Locked user not found!"));

        String dbUsername = lockedUser.getUsername();
        String dbPassword = lockedUser.getPassword();

        loginPage.goTo();
        loginPage.login(dbUsername, dbPassword);

        String errorMessage = loginPage.getErrorMessage();
        Assert.assertTrue(errorMessage.contains("locked out"), "Expected locked out error message not found!");
    }
}