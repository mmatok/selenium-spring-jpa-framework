package com.example.saucedemo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.springframework.stereotype.Component;

@Component
public class OverviewPage extends BasePage{

    @FindBy(className = "title")
    private WebElement title;

    @FindBy(id = "cancel")
    private WebElement cancelButton;

    @FindBy(id = "finish")
    private WebElement finishButton;



    public OverviewPage(WebDriver driver){
        super(driver);
    }

    public String checkTitle(){
        return title.getText();
    }

    public void cancelOverview(){
        cancelButton.click();
    }

    public void finishOverview(){
        finishButton.click();
    }


}
