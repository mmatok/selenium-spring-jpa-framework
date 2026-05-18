package com.example.saucedemo.tests;

import com.example.saucedemo.BaseTest;
import com.example.saucedemo.pages.LoginPage;
import com.example.saucedemo.pages.TopNav;
import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Test;

public class MenuTest extends BaseTest {

    @Autowired LoginPage loginPage;
    @Autowired TopNav topNav;

    @Test(priority = 1)
    public void goToAboutPage(){
        loginPage.goTo();
        loginPage.login("standard_user", "secret_sauce");
        topNav.openMenu();
        topNav.goToAboutPage();
        waitForUrlToContain("saucelabs.com");
    }

    @Test(priority = 2)
    public void logout(){
        loginPage.goTo();
        loginPage.login("standard_user", "secret_sauce");
        topNav.openMenu();
        topNav.logout();
        Assert.assertTrue(loginPage.isLoginButtonDisplayed(), "BUG: Logout failed, login button is not visible!");

    }
}
