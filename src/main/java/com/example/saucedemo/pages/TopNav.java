package com.example.saucedemo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.stereotype.Component;

@Component
public class TopNav extends BasePage {


    @FindBy(id = "react-burger-menu-btn")
    private WebElement menuButton;

    @FindBy(id = "about_sidebar_link")
    private WebElement aboutLink;

    @FindBy(id = "logout_sidebar_link")
    private WebElement logoutLink;

    @FindBy(className = "shopping_cart_link")
    private WebElement shoppingCartIcon;

    public TopNav(WebDriver driver) {
        super(driver);
    }

    public void openMenu() {
        menuButton.click();
        waitForElementToBeClickable(aboutLink);

    }

    public void goToAboutPage() {
        aboutLink.click();

    }

    public void logout() {
        logoutLink.click();
    }

    public void goToCart() {
        shoppingCartIcon.click();
    }
}