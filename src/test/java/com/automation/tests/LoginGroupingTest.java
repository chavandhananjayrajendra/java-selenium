
package com.automation.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginGroupingTest {

    WebDriver driver;

    // Launch browser before every test
    @BeforeMethod
    public void setup() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.saucedemo.com/");
    }
//
//    @BeforeTest
//    public void setup() {
//        driver = new ChromeDriver();
//
//                driver.get("https://www.saucedemo.com/");
//
//
//    }

    // SMOKE TEST: Verify valid login
    @Test(groups = {"smoke"})
    public void validLoginTest() {

        driver.findElement(By.id("user-name"))
                .sendKeys("standard_user");


        driver.findElement(By.id("password"))
                .sendKeys("secret_sauce");

        driver.findElement(By.id("login-button"))
                .click();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("inventory"),
                "Login failed"
        );
    }

    // REGRESSION TEST: Verify invalid login
    @Test(groups = {"regression"})
    public void invalidLoginTest() {

        driver.findElement(By.id("user-name"))
                .sendKeys("invalid_user");

        driver.findElement(By.id("password"))
                .sendKeys("wrong_password");

        driver.findElement(By.id("login-button"))
                .click();

        String errorMessage = driver.findElement(
                By.cssSelector("[data-test='error']")
        ).getText();

        Assert.assertTrue(
                errorMessage.contains("Username and password do not match"),
                "Expected error message was not displayed"
        );
    }

    // REGRESSION TEST: Verify products page after login
    @Test(groups = {"regression"})
    public void productPageTest() {

        driver.findElement(By.id("user-name"))
                .sendKeys("standard_user");

        driver.findElement(By.id("password"))
                .sendKeys("secret_sauce");

        driver.findElement(By.id("login-button"))
                .click();

        String pageTitle = driver.findElement(
                By.className("title")
        ).getText();

        Assert.assertEquals(pageTitle, "Products");
    }

    // SANITY TEST: Verify login page title
    @Test(groups = {"sanity"})
    public void loginPageTitleTest() {

        String title = driver.getTitle();

        Assert.assertEquals(title, "Swag Labs");
    }

    // Close browser after every test
    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}
