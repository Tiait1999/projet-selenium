package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class AddprodectTest {
    WebDriver driver;// definir une variable globale
    @BeforeEach
    public void setup(){
        System.setProperty(
        "webdriver.edge.driver",
        "C:\\Users\\toshiba\\Downloads\\edgedriver_win64\\msedgedriver.exe");
        driver = new EdgeDriver(); 
        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
    }
    
    @AfterEach
    public void tearDown(){
    if(driver!= null){// designe que le navigateur est ouvert 
        driver.quit();// pour fermer le navigateur auromatiquement
        driver=null;// comme le navigateur rest fermer le driver est null
    }
    }

    @Test
    @Tag("produit")
    public void addproduit(){
        assertEquals("https://www.saucedemo.com/inventory.html", driver.getCurrentUrl());
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        assertTrue(driver.findElement(By.id("remove-sauce-labs-backpack")).isDisplayed());
        driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();
        assertTrue(driver.findElement(By.id("remove-sauce-labs-bike-light")).isDisplayed());
        String text =driver.findElement(By.cssSelector("[data-test='shopping-cart-badge']")).getText();
        assertEquals("2",text);
        driver.findElement(By.cssSelector("[data-test='shopping-cart-link']")).click();
        assertEquals("https://www.saucedemo.com/cart.html", driver.getCurrentUrl());
    }
}
