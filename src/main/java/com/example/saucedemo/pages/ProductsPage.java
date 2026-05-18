package com.example.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ProductsPage extends BasePage {

    @FindBy(css = ".title")
    private WebElement productTitle;

    @FindBy(className = "inventory_item_name")
    private List<WebElement> productNames;

    @FindBy(className = "inventory_item")
    private List<WebElement> productCards;

    @FindBy(className = "product_sort_container")
    private WebElement sortDropdown;

    @FindBy(className = "inventory_item_name")
    private List<WebElement> productItemNames;

    @FindBy(className = "inventory_item_price")
    private List<WebElement> productPrices;

    @Autowired
    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public String getTitleText() {
        return productTitle.getText();
    }

    public boolean isTitleDisplayed() {
        return productTitle.isDisplayed();
    }

    public void addProductToCart(String desiredProductName) {
        for (WebElement card : productCards) {

            WebElement nameElement = card.findElement(By.className("inventory_item_name"));

            if (nameElement.getText().equalsIgnoreCase(desiredProductName)) {

                WebElement addToCartButton = card.findElement(By.tagName("button"));
                addToCartButton.click();
                return;
            }
        }
        throw new RuntimeException("Could not find product to add to cart: " + desiredProductName);

    }

    public void viewProductDetails(String desiredProductName) {
        for (WebElement product : productNames) {
            if (product.getText().equalsIgnoreCase(desiredProductName)) {
                product.click();
                return;
            }
        }
        throw new RuntimeException("Product not found on page: " + desiredProductName);
    }

    public void selectSortOption(String visibleText){
        Select dropdown = new Select(sortDropdown);
        dropdown.selectByVisibleText(visibleText);
    }

    public List<String> getAllProductNames(){
        List<String> names = new ArrayList<>();
        for(WebElement element : productItemNames){
            names.add(element.getText());
        }
        return names;
    }

    public List<Double> getProductsPrices(){
        List<Double> prices = new ArrayList<>();
        for(WebElement element : productPrices){
            prices.add(Double.parseDouble(element.getText().replace("$","")));
        }
        return prices;
    }
}
