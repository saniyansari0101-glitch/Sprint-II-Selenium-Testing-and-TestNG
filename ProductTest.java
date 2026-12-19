package com.SauceDemoE_Commerce.E_Commerce;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class ProductTest extends BaseTest {

    // Test Case 1: Verify Products
    @Test(priority = 1)
    public void verifyProducts() {

        login();

        int products = driver.findElements(
            By.className("inventory_item")
        ).size();

        System.out.println("Total Products: " + products);

        Assert.assertTrue(
            products > 0,
            "Products are not displayed"
        );

        System.out.println("Product verification passed");
    }


    // Test Case 2: Verify Product Sorting
    @Test(priority = 2)
    public void verifyProductSorting() {

        login();

        // Find sorting dropdown
        Select sort = new Select(
            driver.findElement(
                By.className("product_sort_container")
            )
        );

        // Select price low to high
        sort.selectByValue("lohi");

        // Wait for sorting value
        WebDriverWait wait = new WebDriverWait(
            driver,
            Duration.ofSeconds(10)
        );

        wait.until(d ->
            "lohi".equals(
                d.findElement(
                    By.className("product_sort_container")
                ).getAttribute("value")
            )
        );

        // Get fresh dropdown value
        String selected = driver.findElement(
            By.className("product_sort_container")
        ).getAttribute("value");

        // Verify sorting
        Assert.assertEquals(
            selected,
            "lohi",
            "Product sorting failed"
        );

        System.out.println("Product sorting passed");
    }
}