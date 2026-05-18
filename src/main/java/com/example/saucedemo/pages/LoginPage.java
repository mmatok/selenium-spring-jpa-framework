package com.example.saucedemo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
public class LoginPage extends BasePage {

    @Value("${saucedemo.url}")
    private String url;

    @FindBy (id = "user-name")
    private WebElement usernameInput;

    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(id = "login-button")
    private WebElement loginButton;

    @FindBy (css = "[data-test='error']")
    private WebElement errorMessage;

    @Autowired
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void goTo() {
        driver.get(url);
    }

    public void login(String username, String password) {
        writeText(usernameInput, username);
        writeText(passwordInput, password);
        click(loginButton);

    }

    public String getErrorMessage(){
        return errorMessage.getText();

    }

    public boolean isLoginButtonDisplayed(){
        wait.until(ExpectedConditions.visibilityOf(loginButton));
        return loginButton.isDisplayed();
    }



}
