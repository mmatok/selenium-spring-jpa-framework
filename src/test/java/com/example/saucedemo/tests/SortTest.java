package com.example.saucedemo.tests;
import com.example.saucedemo.BaseTest;
import com.example.saucedemo.pages.LoginPage;
import com.example.saucedemo.pages.ProductsPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class SortTest extends BaseTest {

    @Autowired LoginPage loginPage;
    @Autowired ProductsPage productsPage;

    @Test(priority = 1)
    public void sortFromZToA(){
        loginPage.goTo();
        loginPage.login("standard_user", "secret_sauce");
        productsPage.selectSortOption("Name (Z to A)");
        List<String> actualNames = productsPage.getAllProductNames();
        List<String> expectedNames = new ArrayList<>(actualNames);
        expectedNames.sort(Collections.reverseOrder());
        Assert.assertEquals(actualNames, expectedNames, "BUG: The products were not sorted correctly from Z to A!");

    }

    @Test(priority = 2)
    public void sortPriceLowToHigh(){
        loginPage.goTo();
        loginPage.login("standard_user", "secret_sauce");
        productsPage.selectSortOption("Price (low to high)");
        List<Double> actualPrices = productsPage.getProductsPrices();
        List<Double> expectedPrices = new ArrayList<>(actualPrices);
        Collections.sort(expectedPrices);
        Assert.assertEquals(actualPrices, expectedPrices, "BUG: Prices are not sorted low to high!");

    }


}
