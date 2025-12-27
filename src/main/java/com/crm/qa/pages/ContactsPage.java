package com.crm.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

import com.crm.qa.base.Testbase;

public class ContactsPage extends Testbase {

    WebDriver driver;

    public ContactsPage(WebDriver driver) {
        this.driver = driver;
    }
  
	By firstName = By.id("first_name");
    By lastName = By.id("surname");
    By company = By.name("client_lookup");
    By saveBtn = By.xpath("//input[@type='submit' and @value='Save']");
    By contactsLabel = By.xpath("//td[contains(text(),'Contacts')]");
    
   
    public String getContactsPageTitle() {
       return driver.getTitle();
    }

    public boolean verifyContactsLabel() {
    	return driver.findElement(By.xpath("//td[contains(text(),'Contacts')]")).isDisplayed();
    }

    public void selectContactsByName(String name) {
    	driver.findElement(By.xpath("//a[text()='"+name+"']//parent::td[@class='datalistrow']"
    			+"//preceding-sibling::td[@class='datalistrow']//input[@name='contact_id']")).click();
    }
    
    public void createNewContact(String title, String firstname, String lastname, String company) {

        Select select = new Select(driver.findElement(By.name("title")));
        select.selectByVisibleText(title);

        driver.findElement(By.id("first_name")).sendKeys(firstname);
        driver.findElement(By.id("surname")).sendKeys(lastname);
        driver.findElement(By.name("client_lookup")).sendKeys(company);
        driver.findElement(saveBtn).click();
       
      
        
    }
}
