package com.SauceDemoE_Commerce.E_Commerce;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import java.time.Duration;

public class BaseTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage().timeouts()
        .implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://www.saucedemo.com/");

        System.out.println("Website opened successfully");
    }

    public void login() {

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
            
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
            
        driver.findElement(By.id("login-button")).click();
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
            System.out.println("Browser closed");
        }
    }
}

