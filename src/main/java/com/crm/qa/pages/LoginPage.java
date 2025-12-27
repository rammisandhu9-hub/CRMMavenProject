package com.crm.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.crm.qa.base.Testbase;

public class LoginPage extends Testbase{

    WebDriver driver;

  

    public LoginPage(WebDriver driver) {
       this.driver = driver;
    }
  
    public String validateLoginPageTitle() {
        return driver.getTitle();
    }

    public boolean validateCRMImage() {
    	WebElement CRMLogo = driver.findElement(By.xpath("//img[contains(@class,'img-responsive')]"));
    	
    	return CRMLogo.isDisplayed();
    }
    
    
    public HomePage login(String un, String pwd) {
       
        driver.findElement(By.name("username")).sendKeys(un);
        driver.findElement(By.name("password")).sendKeys(pwd);
        
        WebElement loginBtn = driver.findElement(By.xpath("//input[@type='submit']"));
        try {
            loginBtn.click();  // Normal click
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", loginBtn); // WebElement passed
        }


       

        return new HomePage(driver);
    }
    }
    
