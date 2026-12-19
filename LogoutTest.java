package com.SauceDemoE_Commerce.E_Commerce;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LogoutTest extends BaseTest {

    @Test
    public void verifyLogout() {

        login();

        driver.findElement(
            By.id("react-burger-menu-btn")
        ).click();

        driver.findElement(
            By.id("logout_sidebar_link")
        ).click();

        boolean loginButton = driver.findElement(
            By.id("login-button")
        ).isDisplayed();

        Assert.assertTrue(loginButton);

        System.out.println("Logout successful");
    }
}