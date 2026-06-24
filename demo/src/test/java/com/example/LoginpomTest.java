package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import com.example.POM.LoginPage;


public class LoginpomTest {
    WebDriver driver;// definir une variable globale
    LoginPage lp;
    @BeforeEach
    public void setup(){
        driver = new ChromeDriver(); 
        lp = new LoginPage(driver);
        driver.get("https://www.saucedemo.com/");
    }
    @AfterEach
    public void tearDown(){
    if(driver!= null){// designe que le navigateur est ouvert 
        driver.quit();// pour fermer le navigateur auromatiquement
        driver=null;// comme le navigateur rest fermer le driver est null
    }
    }
    @Test
    @Tag("smoke")
    public void loginvalid(){
    //WebDriver driver = new ChromeDriver();
    //driver.get("https://www.saucedemo.com/");
    lp.saisirusername("standard_user");
    lp.saisirpass("secret_sauce");
    lp.cliclog();
    assertEquals("https://www.saucedemo.com/inventory.html", driver.getCurrentUrl());
    }
    @Test
    @Tag("invalide")
    public void logininvalide(){
    //WebDriver driver = new ChromeDriver();
    //driver.get("https://www.saucedemo.com/");
    lp.saisirusername("standard_user");
    lp.saisirpass("secret_sau");
    lp.cliclog();
    String errmsg = lp.getmessage();
    assertEquals("Epic sadface: Username and password do not match any user in this service", errmsg);
    //assertTrue(driver.findElement(By.cssSelector('[data-test="error"]')).isDisplayed());
    }
}