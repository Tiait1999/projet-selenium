package com.example.PF;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class checkoutPF {
    WebDriver driver;
    //definir les locators
     @FindBy(id="first-name")
    private WebElement first;

    @FindBy(id="last-name")
    private WebElement name;

    @FindBy(id="postal-code")
    private WebElement codepostal;

    @FindBy(id="continue")
    private WebElement continu;

    //definir les methodes
      public checkoutPF(WebDriver driver){
        this.driver=driver;
        PageFactory.initElements(driver,this); //initialiser page factory
    }
    public void saisirfirstname(String u){
        first.sendKeys(u);
    }
    
    public void saisirlastname(String p){
        name.sendKeys(p);
    }

    public void saisircodepostale(String p){
        codepostal.sendKeys(p);
    }
    public void clickcontinue(){
       continu.click() ;
    }


}
