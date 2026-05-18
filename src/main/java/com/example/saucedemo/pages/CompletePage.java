package com.example.saucedemo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.springframework.stereotype.Component;

@Component
public class CompletePage extends BasePage {

    @FindBy(className = "complete-header")
    private WebElement header;

    public CompletePage(WebDriver driver) {
        super(driver);

    }

    public String getHeader() {
        return header.getText();
    }


}

