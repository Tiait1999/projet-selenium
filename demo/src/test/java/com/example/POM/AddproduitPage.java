package com.example.POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AddproduitPage {
WebDriver driver;
//locators
By produit1 = By.id("add-to-cart-sauce-labs-backpack");
By remouvep1 = By.id("remove-sauce-labs-backpack");
By produit2 = By.id("add-to-cart-sauce-labs-bike-light");
By remouvep2 =By.id("remove-sauce-labs-bike-light");
By panier = By.cssSelector("[data-test='shopping-cart-link']");
By apprpanier = By.cssSelector("[data-test='shopping-cart-badge']");
//methode
public  AddproduitPage(WebDriver driver){
    this.driver=driver;
}
public void selectionp1(){
    driver.findElement(produit1).click();
}
public String remouve1(){
    return driver.findElement(remouvep1).getText();
}
public void selectionp2(){
    driver.findElement(produit2).click();
}
public String remouve2(){
 return driver.findElement(remouvep2).getText();
}
public void clickpanier(){
    driver.findElement(panier).click();
}
public String charp(){
    return driver.findElement(apprpanier).getText();
    
}
}
