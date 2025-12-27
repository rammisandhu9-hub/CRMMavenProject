package com.crm.qa.testcases;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.crm.qa.base.Testbase;
import com.crm.qa.pages.ContactsPage;
import com.crm.qa.pages.HomePage;
import com.crm.qa.pages.LoginPage;
import com.crm.qa.util.TestUtil;

public class ContactsPageTest extends Testbase {

    LoginPage loginPage;
    HomePage homePage;
    TestUtil testUtil;
    ContactsPage contactsPage;

    String sheetName = "contacts";

    		
    		public ContactsPageTest() {
        super();
    }

    		@BeforeMethod
    		public void setUp() throws InterruptedException {
    		    initialization();
    		    testUtil = new TestUtil(driver);
    		    loginPage = new LoginPage(driver);
    		    homePage = loginPage.login(props.getProperty("username"), props.getProperty("password"));
    		    testUtil.waitForMilliseconds(3000);  
    		    testUtil.switchToFrame();

    		    contactsPage = homePage.clickOnContactsLink();
    		}
       

    @Test(priority = 1)
    public void verifyContactsPageLabel() {
        Assert.assertTrue(contactsPage.verifyContactsLabel(), "Contacts label is missing on the Page");
    }

     @Test(priority = 2)
    
     public void selectSingleContactsTest() {
    	 contactsPage.selectContactsByName("Nishan Singh");
     }

     @Test(priority = 3)
     
     public void selectMultipleContactsTest() {
    	 contactsPage.selectContactsByName("Raman Sandhu");
    	 contactsPage.selectContactsByName("Nishan Singh");
     }
     
    @DataProvider
    public Object[][] getCRMTestData() throws EncryptedDocumentException, IOException {
    	Object data[][] = TestUtil.getTestData(sheetName);
      return data;
    }

    @Test(priority = 4 , dataProvider = "getCRMTestData")
    public void validateCreateNewContact(String title, String firstname, String lastname, String company ) {
        homePage.clickOnNewContactLink(); 
        //contactsPage.createNewContact("Mr.", "Raman", "Sandhu", "The Hair Matrix");
        contactsPage.createNewContact(title, firstname, lastname, company);
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
