package com.crm.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.qa.base.Testbase;

public class HomePage extends Testbase {

	WebDriver driver;
	
	
	  @FindBy(xpath = "//td[contains(text(),'User: rammi sandhu')]")
	    WebElement userNameLabel;
	  
	    
	    @FindBy(xpath = "//a[contains(text(),'Contacts')]")
		WebElement contactsLink;
	    
	    @FindBy(xpath = "//a[contains(text(),'New Contact')]")
		WebElement newContactLink;
	    
	    @FindBy(xpath = "//a[contains(text(),'Deals')]")
		WebElement dealsLink;
	    
	    @FindBy(xpath = "//a[contains(text(),'Tasks')]")
		WebElement tasksLink;
	    
	    @FindBy(xpath = "//a[contains(text(),'Cases')]")
		WebElement casesLink;
	    
	    @FindBy(xpath = "//a[contains(text(),'Call')]")
		WebElement callLink;

	   
	    public HomePage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }
	    public String getHomePageTitle() {
	        return driver.getTitle();
	    }
	   
	    public WebElement getUserNameLabel() {
	        return userNameLabel;
	    }
	    public boolean VerifyCorrectUserName() {
	    	return userNameLabel.isDisplayed();
	    }
	    	

	     public ContactsPage clickOnContactsLink() {
	    	    contactsLink.click();
	    	    return new ContactsPage(driver);
	    	}
	     public DealsPage clickOnDealsLink() {
	    	    dealsLink.click();
	            return new DealsPage(driver);
	     }
	     public TasksPage clickOnTasksLink() {
	    	    tasksLink.click();
	    	    return new TasksPage();
	     }
	     
	     public CasesPage clickOnCasesLink() {
	    	    casesLink.click();
	    	    return new CasesPage();
	     }
	     
	     public CallPage clickOnCallLink() {
	    	    callLink.click();
	    	    return new CallPage();
	     }
         
	     
	     public void clickOnNewContactLink() {
	       Actions action = new Actions(driver);
	         action.moveToElement(contactsLink).build().perform();

	         newContactLink.click();
	     }
	    	 
	     }
	      
	     
	     
	     

	    	




