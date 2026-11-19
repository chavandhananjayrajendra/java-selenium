package com.automation.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;


@Listeners(TestListener.class)
public class LoginTestwithReport {

    WebDriver driver;

    // Test 1: Verify login page title
    @Test
    public void verifyPageTitle() {

        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");

        Assert.assertEquals(driver.getTitle(), "Swag Labs");

        driver.quit();
    }

    // Test 2: Verify username field
    @Test
    public void verifyUsernameField() {

        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");

        Assert.assertTrue(
                driver.findElement(By.id("user-name")).isDisplayed()
        );

        driver.quit();
    }

    // Test 3: Verify password field
    @Test
    public void verifyPasswordField() {

        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");

        Assert.assertTrue(
                driver.findElement(By.id("password")).isDisplayed()
        );

        driver.quit();
    }

    // Test 4: Verify login button
    @Test
    public void verifyLoginButton() {

        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");

        Assert.assertTrue(
                driver.findElement(By.id("login-button")).isEnabled()
        );

        driver.quit();
    }

    // Test 5: Verify valid login
    @Test
    public void verifyValidLogin() {

        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");

        driver.findElement(By.id("user-name"))
                .sendKeys("standard_user");

        driver.findElement(By.id("password"))
                .sendKeys("secret_sauce");

        driver.findElement(By.id("login-button")).click();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("inventory")
        );

        driver.quit();
    }

    // Test 6: Demonstrate skipped test
    @Test
    public void skippedTest() {

        throw new SkipException("Skipping for report demonstration");
    }
}
