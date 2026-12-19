package com.SauceDemoE_Commerce.E_Commerce;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class CartTest extends BaseTest {

    // Test Case 1: Add Product To Cart
    @Test(priority = 1)
    public void addToCart() {

        login();

        WebDriverWait wait = new WebDriverWait(
            driver, Duration.ofSeconds(10)
        );

        // Click Add To Cart
        wait.until(ExpectedConditions.elementToBeClickable(
            By.id("add-to-cart-sauce-labs-backpack")
        )).click();

        // Open Shopping Cart
        wait.until(ExpectedConditions.elementToBeClickable(
            By.className("shopping_cart_link")
        )).click();

        // Verify Product
        String product = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.className("inventory_item_name")
            )
        ).getText();

        Assert.assertEquals(
            product,
            "Sauce Labs Backpack",
            "Product not added to cart"
        );

        System.out.println("Product added successfully");
    }


    // Test Case 2: Remove Product From Cart
    @Test(priority = 2)
    public void removeFromCart() {

        login();

        WebDriverWait wait = new WebDriverWait(
            driver, Duration.ofSeconds(10)
        );

        // Add Product
        wait.until(ExpectedConditions.elementToBeClickable(
            By.id("add-to-cart-sauce-labs-backpack")
        )).click();

        // Open Cart
        wait.until(ExpectedConditions.elementToBeClickable(
            By.className("shopping_cart_link")
        )).click();

        // Remove Product
        wait.until(ExpectedConditions.elementToBeClickable(
            By.id("remove-sauce-labs-backpack")
        )).click();

        // Wait until Remove button disappears
        wait.until(
            ExpectedConditions.invisibilityOfElementLocated(
                By.id("remove-sauce-labs-backpack")
            )
        );

        // Verify Cart Is Empty
        int count = driver.findElements(
            By.className("cart_item")
        ).size();

        Assert.assertEquals(
            count,
            0,
            "Cart is not empty"
        );

        System.out.println("Product removed successfully");
    }
}