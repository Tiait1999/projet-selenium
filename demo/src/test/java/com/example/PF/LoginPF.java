package com.example.PF;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPF {
    WebDriver driver;
    // definir les locators au niveau de page factory
    @FindBy(id="user-name")
    private WebElement username;
    
    @FindBy(id="password")
    private WebElement password;

    @FindBy(id="login-button")
    private WebElement login;

    @FindBy(css="[data-test='error']")
    private WebElement mserr;

    public LoginPF(WebDriver driver){
        this.driver=driver;
        PageFactory.initElements(driver,this); //initialiser page factory
    }

    public void saisiruser(String u){
        username.sendKeys(u);
    }
    
    public void saisirpass(String p){
        password.sendKeys(p);
    }

    public void clicklogin(){
        login.click();
    }

    public String messageerr(){
      return mserr.getText();
    }

    public void seconnecter(String u, String p){
        username.sendKeys(u);
        password.sendKeys(p);
        login.click();
    }
}
