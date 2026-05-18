package com.example.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CartPage extends BasePage {


    @FindBy(id = "continue-shopping")
    private WebElement continueShoppingButton;

    @FindBy(id = "checkout")
    private WebElement checkoutButton;

    @FindBy(className = "cart_item_label")
    private List<WebElement> listOfProducts;

    @Autowired
    public CartPage(WebDriver driver) {
        super(driver);
    }

    public void returnToShopping() {
        continueShoppingButton.click();

    }

    public void goToCheckout(){
        checkoutButton.click();
    }

    public void removeProductFromCart(String productName){
        for(WebElement card : listOfProducts){
            WebElement nameElement = card.findElement(By.className("inventory_item_name"));
            if(nameElement.getText().equalsIgnoreCase(productName)){
                card.findElement(By.tagName("button")).click();
                return;
            }
        }

        throw new RuntimeException("Product not found on page: " + productName);

    }

    public boolean isProductInCart(String productName){
        for (WebElement card : listOfProducts){
            WebElement nameElement = card.findElement(By.className("inventory_item_name"));
            if(nameElement.getText().equalsIgnoreCase(productName)){
                return true;
            }
        }
        return false;
    }



}
