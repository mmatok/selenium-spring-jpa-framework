package com.example.saucedemo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.springframework.stereotype.Component;



@Component
public class ProductPage extends BasePage{

    @FindBy(id="add-to-cart")
    private WebElement addToCartButton;

    @FindBy(id="back-to-products")
    private WebElement backToProductsButton;

    @FindBy(className = "shopping_cart_link")
    private WebElement shoppingCartLink;



    public ProductPage(WebDriver driver){
        super(driver);
    }

    public void addProductToCart(){
        addToCartButton.click();

    }

    public void backToProductsPage(){
        backToProductsButton.click();
    }

    public void clickShoppingCartLink(){
        shoppingCartLink.click();
    }




}
