package com.example.PF;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class verificationPF {
    WebDriver driver;
    //locators
    @FindBy(css="[data-test='complete-header']")
    private WebElement message;

    public verificationPF(WebDriver driver){
        this.driver=driver;
        PageFactory.initElements(driver,this); //initialiser page factory
    }
    public String appamessage(){
        return message.getText();
    }
}
