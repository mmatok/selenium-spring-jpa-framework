package com.example.saucedemo.tests;

import com.example.saucedemo.BaseTest;
import com.example.saucedemo.pages.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class CheckoutTest extends BaseTest {

    @Autowired TopNav topNav;
    @Autowired LoginPage loginPage;
    @Autowired ProductsPage productsPage;
    @Autowired CartPage cartPage;
    @Autowired CheckoutPage checkoutPage;
    @Autowired OverviewPage overviewPage;
    @Autowired CompletePage completePage;

    @Test(priority = 1)
    public void completePurchaseTest(){
        loginPage.goTo();
        loginPage.login("standard_user", "secret_sauce");
        productsPage.addProductToCart("Sauce Labs Backpack");
        productsPage.addProductToCart("Sauce Labs Bike Light");
        topNav.goToCart();
        cartPage.goToCheckout();
        checkoutPage.fillDetails("Michal", "Chen", "233333");
        checkoutPage.continueToOverview();
        Assert.assertEquals(overviewPage.checkTitle(), "Checkout: Overview");
        overviewPage.finishOverview();
        Assert.assertEquals(completePage.getHeader(), "Thank you for your order!");

    }

    @Test(priority = 2)
    public void failedToContinueTest(){
        loginPage.goTo();
        loginPage.login("standard_user", "secret_sauce");
        productsPage.addProductToCart("Sauce Labs Backpack");
        productsPage.addProductToCart("Sauce Labs Bike Light");
        topNav.goToCart();
        cartPage.goToCheckout();
        checkoutPage.continueToOverview();
        Assert.assertEquals(checkoutPage.getErrorMessage(), "Error: First Name is required");
    }

}
