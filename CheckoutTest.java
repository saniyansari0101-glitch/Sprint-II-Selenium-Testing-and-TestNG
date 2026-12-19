package com.SauceDemoE_Commerce.E_Commerce;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {

    @Test
    public void completeCheckout() {

        login();

        WebDriverWait wait =
            new WebDriverWait(driver, Duration.ofSeconds(10));

        // Add product
        driver.findElement(
            By.id("add-to-cart-sauce-labs-backpack")
        ).click();

        // Open cart
        driver.findElement(
            By.className("shopping_cart_link")
        ).click();

        // Checkout
        driver.findElement(
            By.id("checkout")
        ).click();

        // Customer details
        driver.findElement(
            By.id("first-name")
        ).sendKeys("Rahul");

        driver.findElement(
            By.id("last-name")
        ).sendKeys("Sharma");

        driver.findElement(
            By.id("postal-code")
        ).sendKeys("401203");

        // Continue
        driver.findElement(
            By.id("continue")
        ).click();

        // Wait for checkout overview page
        wait.until(
            ExpectedConditions.urlContains("checkout-step-two.html")
        );

        // Wait for Finish button
        wait.until(
            ExpectedConditions.elementToBeClickable(
                By.id("finish")
            )
        ).click();

        // Verify confirmation
        String message = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.className("complete-header")
            )
        ).getText();

        Assert.assertEquals(
            message,
            "Thank you for your order!"
        );

        System.out.println("Order placed successfully");
    }
}