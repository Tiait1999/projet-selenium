package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import com.example.PF.LoginPF;
import com.example.PF.cardPF;
import com.example.PF.checkoutPF;
import com.example.PF.chekPF;
import com.example.PF.produitPF;
import com.example.PF.verificationPF;


public class e2eTest {
    WebDriver driver;// definir une variable globale
    LoginPF lp;
    produitPF ld;
    cardPF lc;
    checkoutPF lo;
    chekPF lk;
    verificationPF lv;
    @BeforeEach
    public void setup(){
        System.setProperty(
        "webdriver.edge.driver",
        "C:\\Users\\toshiba\\Downloads\\edgedriver_win64\\msedgedriver.exe");
        driver = new EdgeDriver(); 
        lp = new LoginPF(driver);
        ld = new produitPF(driver);
        lc = new cardPF(driver);
        lo = new checkoutPF(driver);
        lk = new chekPF(driver);
        lv = new verificationPF(driver);

        driver.get("https://www.saucedemo.com/");
        lp.seconnecter("standard_user","secret_sauce");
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
        assertEquals("Remove",ld.removep1());
        assertEquals("1", ld.charp());
        ld.clickpanier();
        assertEquals("https://www.saucedemo.com/cart.html", driver.getCurrentUrl());
        //clique sur remouve
        lc.clickremouve();
        // clique sur continue shooping
        lc.clickbtnconti();
        // rediriger ver url 
        assertEquals("https://www.saucedemo.com/inventory.html", driver.getCurrentUrl());
        // selectionner un autre produit
        ld.selectionp2();
        assertEquals("Remove",ld.removep2());
        ld.clickpanier();
        assertEquals("https://www.saucedemo.com/cart.html", driver.getCurrentUrl());
        lc.checkout();
        // rediriger vers l'autre url
        assertEquals("https://www.saucedemo.com/checkout-step-one.html", driver.getCurrentUrl());
        lo.saisirfirstname("tina");
        lo.saisirlastname("ait ziane");
        lo.saisircodepostale("75019");
        lo.clickcontinue();
        assertEquals("https://www.saucedemo.com/checkout-step-two.html", driver.getCurrentUrl());
        assertEquals("Sauce Labs Bike Light",lk.appaproduit());
        assertEquals("$9.99",lk.appaprix());
        lk.clickfinish();
        assertEquals("https://www.saucedemo.com/checkout-complete.html", driver.getCurrentUrl());
        assertEquals("Thank you for your order!",lv.appamessage());
    }
}
