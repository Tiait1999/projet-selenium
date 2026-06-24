    package com.example;

    import static org.junit.jupiter.api.Assertions.assertEquals;

    import java.net.MalformedURLException;
    import java.net.URL;
    import java.time.Duration;

    import org.junit.jupiter.api.AfterEach;
    import org.junit.jupiter.api.BeforeEach;
    import org.junit.jupiter.api.Tag;
    import org.junit.jupiter.api.Test;
    import org.openqa.selenium.By;
    import org.openqa.selenium.WebDriver;
    import org.openqa.selenium.chrome.ChromeDriver;
    import org.openqa.selenium.chrome.ChromeOptions;
    import org.openqa.selenium.edge.EdgeDriver;
    import org.openqa.selenium.edge.EdgeOptions;
    import org.openqa.selenium.firefox.FirefoxDriver;
    import org.openqa.selenium.firefox.FirefoxOptions;
    import org.openqa.selenium.remote.RemoteWebDriver;
    import org.openqa.selenium.support.ui.ExpectedConditions;
    import org.openqa.selenium.support.ui.WebDriverWait;

    public class GridTest {
        WebDriver driver;// definir une variable globale
        @BeforeEach
        public void setup(){
        //System.setProperty(
        //"webdriver.edge.driver",
        //"C:\\Users\\toshiba\\Downloads\\edgedriver_win64\\msedgedriver.exe");
        String nav = System.getProperty("browser","chrome");
        switch (nav){
            case "firefox":
                driver = new FirefoxDriver();
            break;
            case "chrome":
                driver = new ChromeDriver();
            break;
            case "edge":
                driver = new EdgeDriver();
            break;
            case "grid":
            URL gridurl = null; //gridurl est simplement l'adresse du Hub — c'est là où ton code va envoyer ses demandes de test.
            try {
                 gridurl=new URL("http://127.0.0.1:4444");
                } catch (MalformedURLException e) {
                e.printStackTrace();
                }
            ChromeOptions co = new ChromeOptions();
            FirefoxOptions fo = new FirefoxOptions();
            EdgeOptions eo = new EdgeOptions();
            driver = new RemoteWebDriver(gridurl,eo); //Crée un driver distant qui parle au Hub
            break;
            default:
            driver = new ChromeDriver();
            }
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));// attente implicite
            //driver = new ChromeDriver(); 
            driver.get("https://www.saucedemo.com/");
        }
        @AfterEach
        public void tearDown(){
        if(driver!= null){// designe que le navigateur est ouvert 
            driver.quit();// pour fermer le navigateur auromatiquement
            driver=null;// comme le navigateur rest fermer le driver est null
        }
        }
        @Test
        @Tag("smoke")
        public void loginvalid(){
        //WebDriver driver = new ChromeDriver();
        //driver.get("https://www.saucedemo.com/");
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(15)); // attente explicite
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login-button"))).click();
        //driver.findElement(By.id("login-button")).click();
        assertEquals("https://www.saucedemo.com/inventory.html", driver.getCurrentUrl());
        }
        @Test
        @Tag("invalide")
        public void logininvalide(){
        //WebDriver driver = new ChromeDriver();
        //driver.get("https://www.saucedemo.com/");
        driver.findElement(By.id("user-name")).sendKeys("standard_us");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
        String errmsg = driver.findElement(By.cssSelector("[data-test='error']")).getText();
        assertEquals("Epic sadface: Username and password do not match any user in this service", errmsg);
        //assertTrue(driver.findElement(By.cssSelector('[data-test="error"]')).isDisplayed());

        }
    }
