package com.SauceDemoE_Commerce.E_Commerce;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(priority = 1)
    public void validLogin() {

        login();

        String title = driver.getTitle();

        Assert.assertEquals(title, "Swag Labs");

        System.out.println("Valid login passed");
    }

    @Test(priority = 2)
    public void invalidLogin() {

        driver.findElement(By.id("user-name"))
        .sendKeys("wrong_user");

        driver.findElement(By.id("password"))
        .sendKeys("wrong_password");

        driver.findElement(By.id("login-button"))
        .click();

        String error = driver.findElement(
            By.cssSelector("[data-test='error']")
        ).getText();

        Assert.assertTrue(error.contains("Username and password"));

        System.out.println("Invalid login test passed");
    }

    @Test(priority = 3)
    public void emptyLogin() {

        driver.findElement(By.id("login-button")).click();

        String error = driver.findElement(
            By.cssSelector("[data-test='error']")
        ).getText();

        Assert.assertTrue(error.contains("Username is required"));

        System.out.println("Empty login test passed");
    }
}