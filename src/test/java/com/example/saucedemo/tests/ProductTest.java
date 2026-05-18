package com.example.saucedemo.tests;

import com.example.saucedemo.BaseTest;
import com.example.saucedemo.pages.CartPage;
import com.example.saucedemo.pages.LoginPage;
import com.example.saucedemo.pages.ProductPage;
import com.example.saucedemo.pages.ProductsPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductTest extends BaseTest {

    @Autowired LoginPage loginPage;
    @Autowired ProductsPage productsPage;
    @Autowired ProductPage productPage;
    @Autowired CartPage cartPage;

    @Test (priority = 1)
    public void addProductToCart(){
        loginPage.goTo();
        loginPage.login("standard_user", "secret_sauce");
        productsPage.viewProductDetails("Sauce Labs Backpack");
        productPage.addProductToCart();
        productPage.clickShoppingCartLink();
        Assert.assertTrue(cartPage.isProductInCart("Sauce Labs Backpack"), "Backpack was not in the cart!");

    }

    @Test(priority = 2)
    public void sortFromZToA(){

    }


}
