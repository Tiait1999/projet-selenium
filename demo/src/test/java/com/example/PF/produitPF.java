package com.example.PF;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class produitPF {
    WebDriver driver;
    // definier les locator
   @FindBy (id="add-to-cart-sauce-labs-backpack")
   private WebElement produit1;
  
   @FindBy(id="remove-sauce-labs-backpack")
   private WebElement remove1;

   @FindBy(id="add-to-cart-sauce-labs-bike-light")
   private WebElement produit2;

   @FindBy(id="remove-sauce-labs-bike-light")
   private WebElement remove2;

   @FindBy(css="[data-test='shopping-cart-link']")
   private WebElement panier;

   @FindBy(css="[data-test='shopping-cart-badge']")
   private WebElement apppanier;

   public produitPF(WebDriver driver){
    this.driver = driver;
    PageFactory.initElements(driver,this);
   }
   public void selectionp1(){
    produit1.click();
   }
   public String removep1(){
    return remove1.getText();
   }
   public void selectionp2(){
    produit2.click();
   }
   public String removep2(){
    return remove2.getText();
   }
   public void clickpanier(){
    panier.click();
   }
   public String charp(){
    return apppanier.getText();
   }


    
    
}
