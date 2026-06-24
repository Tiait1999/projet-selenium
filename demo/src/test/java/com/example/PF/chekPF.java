package com.example.PF;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class chekPF {
    WebDriver driver;
    // locators
    @FindBy(id="item_0_title_link")
    private WebElement produit;

    @FindBy(css=".inventory_item_price")
    private WebElement prix;

    @FindBy(id="finish")
    private WebElement btnfinish;


    public chekPF(WebDriver driver){
        this.driver=driver;
        PageFactory.initElements(driver,this); //initialiser page factory
    }
    public String appaproduit(){
        return produit.getText();
    }
    
    public String appaprix(){
        return prix.getText();
    }
    public void clickfinish(){
        btnfinish.click();
    }
}
