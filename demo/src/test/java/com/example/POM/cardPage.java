package com.example.POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class cardPage {
WebDriver driver;
// locator
// clique sur remouve
By remouve = By.id("remove-sauce-labs-backpack");
//clique sur continue shoping
By bouttoncontinue = By.id("continue-shopping");
//clique sur chekout
By out = By.id("checkout");
//methode
public cardPage(WebDriver driver){
    this.driver=driver;
}
public void clickremouve(){
 driver.findElement(remouve).click();
}
public void clickbtnconti(){
driver.findElement(bouttoncontinue).click();
}
public void checkout(){
driver.findElement(out).click();
}
}
