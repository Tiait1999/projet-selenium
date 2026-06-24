package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import com.example.POM.AddproduitPage;
import com.example.POM.LoginPage;
import com.example.POM.cardPage;

public class cardTest {
    WebDriver driver;// definir une variable globale
    LoginPage lp;
    AddproduitPage ld;
    cardPage lc;
    @BeforeEach
    public void setup(){
        System.setProperty(
        "webdriver.edge.driver",
        "C:\\Users\\toshiba\\Downloads\\edgedriver_win64\\msedgedriver.exe");
        driver = new EdgeDriver(); 
        lp = new LoginPage(driver);
        ld = new AddproduitPage(driver);
        lc = new cardPage(driver);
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
    public void card(){
        assertEquals("https://www.saucedemo.com/inventory.html", driver.getCurrentUrl());
        ld.selectionp1();
        assertEquals("Remove",ld.remouve1());
        assertEquals("1", ld.charp());
        ld.clickpanier();
        assertEquals("https://www.saucedemo.com/cart.html", driver.getCurrentUrl());
        // clique sur remouve
        lc.clickremouve();
        // clique sur continue shooping
        lc.clickbtnconti();
        // rediriger ver url 
        assertEquals("https://www.saucedemo.com/inventory.html", driver.getCurrentUrl());
        // selectionner un autre produit
        ld.selectionp2();
        assertEquals("Remove",ld.remouve2());
        ld.clickpanier();
        assertEquals("https://www.saucedemo.com/cart.html", driver.getCurrentUrl());
        lc.checkout();
        // rediriger vers l autre url
        assertEquals("https://www.saucedemo.com/checkout-step-one.html", driver.getCurrentUrl());
        


        }
    
}
