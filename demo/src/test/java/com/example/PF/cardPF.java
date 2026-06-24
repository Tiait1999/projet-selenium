package com.example.PF;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class cardPF{
    WebDriver driver;
    // les locators
    @FindBy(id="remove-sauce-labs-backpack")
    private WebElement clicrem;

    @FindBy(id="continue-shopping")
    private WebElement clicconshop;

    @FindBy(id="checkout")
    private WebElement clickchecout;
    
    public cardPF(WebDriver driver){
        this.driver=driver;
        PageFactory.initElements(driver,this); //initialiser page factory
    }
    public void clickremouve(){
    clicrem.click();
    }
    public void clickbtnconti(){
    clicconshop.click();
    }
    public void checkout(){
    clickchecout.click();
    }

}
