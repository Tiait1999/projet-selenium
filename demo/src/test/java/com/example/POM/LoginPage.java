package com.example.POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
   WebDriver driver;
   // locators
   By username = By.id("user-name");
   By password = By.id("password");
   By login = By.id("login-button");
   By msser = By.cssSelector("[data-test='error']");

   //methode
   public LoginPage(WebDriver driver){
   this.driver = driver;
   }
   public void saisirusername(String u){
    driver.findElement(username).sendKeys(u);
   }
   public void saisirpass(String p){
   driver.findElement(password).sendKeys(p);
   }
   public void cliclog(){
   driver.findElement(login).click();
   }
   public String getmessage(){
    return driver.findElement(msser).getText();
   }

}

