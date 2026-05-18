package com.example.saucedemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.testng.AbstractTestNGSpringContextTests;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;

import java.time.Duration;

@SpringBootTest(classes = SauceDemoApplication.class)
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class BaseTest extends AbstractTestNGSpringContextTests {

    @Autowired
    protected WebDriver driver;

    @BeforeClass
    public void setupClass() {
        if (driver != null) {
            driver.manage().window().maximize();
        }
    }

    @AfterMethod
    public void cleanUpState() {
        if (driver != null) {
            driver.manage().deleteAllCookies();
        }
    }


    @AfterClass
    public void afterMethod() {
        driver.quit();
    }

    protected void waitForUrlToContain(String urlChunk) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains(urlChunk));
    }
}

