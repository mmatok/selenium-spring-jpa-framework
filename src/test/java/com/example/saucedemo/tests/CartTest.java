package com.example.saucedemo.tests;

import com.example.saucedemo.BaseTest;
import com.example.saucedemo.pages.CartPage;
import com.example.saucedemo.pages.LoginPage;
import com.example.saucedemo.pages.ProductsPage;
import com.example.saucedemo.pages.TopNav;
import org.openqa.selenium.WebElement;
import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class CartTest extends BaseTest {

    @Autowired TopNav topNav;
    @Autowired private LoginPage loginPage;
    @Autowired private ProductsPage productsPage;
    @Autowired private CartPage cartPage;

    @Test(priority = 1)
    public void testAddProductToCart(){
        loginPage.goTo();
        loginPage.login("standard_user", "secret_sauce");
        productsPage.addProductToCart("Sauce Labs Backpack");
        productsPage.addProductToCart("Sauce Labs Bike Light");
        topNav.goToCart();
        Assert.assertTrue(cartPage.isProductInCart("Sauce Labs Backpack"), "Backpack was not in the cart!");
        Assert.assertTrue(cartPage.isProductInCart("Sauce Labs Bike Light"), "Bike Light was not in the cart!");

        cartPage.returnToShopping();

            }

        @Test(priority = 2)
        public void testRemoveProductFromCart(){
        loginPage.goTo();
        loginPage.login("standard_user", "secret_sauce");
        productsPage.addProductToCart("Sauce Labs Backpack");
        productsPage.addProductToCart("Sauce Labs Bike Light");
        topNav.goToCart();
        cartPage.removeProductFromCart("Sauce Labs Backpack");
        cartPage.removeProductFromCart("Sauce Labs Bike Light");
        Assert.assertFalse(cartPage.isProductInCart("Sauce Labs Backpack"), "Backpack was STILL in the cart after removal!");
        Assert.assertFalse(cartPage.isProductInCart("Sauce Labs Bike Light"), "Bike Light was STILL in the cart after removal!");
        }
        }






