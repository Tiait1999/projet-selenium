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

import com.example.POM.AddproduitPage;
import com.example.POM.LoginPage;

public class addproductpomTest {
    WebDriver driver;// definir une variable globale
    LoginPage lp;
    AddproduitPage ld;
    @BeforeEach
    public void setup(){
        System.setProperty(
        "webdriver.edge.driver",
        "C:\\Users\\toshiba\\Downloads\\edgedriver_win64\\msedgedriver.exe");
        driver = new EdgeDriver(); 
        lp = new LoginPage(driver);
        ld = new AddproduitPage(driver);
        driver.get("https://www.saucedemo.com/");
        lp.saisirusername("standard_user");
        lp.saisirpass("secret_sauce");
        lp.cliclog();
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
        ld.selectionp1();
        assertEquals("Remove",ld.remouve1());
        ld.selectionp2();
        assertEquals("Remove",ld.remouve2());
        assertEquals("2", ld.charp());
        ld.clickpanier();
        assertEquals("https://www.saucedemo.com/cart.html", driver.getCurrentUrl());
    }
    
}
