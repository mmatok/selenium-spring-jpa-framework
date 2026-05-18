package com.example.saucedemo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.stereotype.Component;

import java.time.Duration;

@Component
public class CheckoutPage extends BasePage {

    @FindBy(id = "first-name")
    private WebElement firstName;

    @FindBy(id= "last-name")
    private WebElement lastName;

    @FindBy(id= "postal-code")
    private WebElement postalCode;

    @FindBy(id="continue")
    private WebElement continueButton;

    @FindBy(id="cancel")
    private WebElement cancelButton;

    @FindBy(css = "[data-test='error']")
    private WebElement errorMessage;

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public void fillDetails(String firstNameValue, String lastNameValue, String postalCodeValue) {
        firstName.sendKeys(firstNameValue);
        lastName.sendKeys(lastNameValue);
        postalCode.sendKeys(postalCodeValue);

    }

    public void continueToOverview(){
    continueButton.click();
    }

    public void cancelToCart(){
        cancelButton.click();
    }

    public String getErrorMessage(){
        return errorMessage.getText();
    }

}
