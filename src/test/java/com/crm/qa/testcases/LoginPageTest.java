package com.crm.qa.testcases;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.crm.qa.base.Testbase;
import com.crm.qa.pages.HomePage;
import com.crm.qa.pages.LoginPage;
import com.crm.qa.util.TestUtil;

public class LoginPageTest extends Testbase {

    LoginPage loginPage;
    HomePage homePage;
    TestUtil testUtil;
    
    public LoginPageTest() {
        super();
    }

    @BeforeMethod
    public void setUp() {
        initialization(); 
        testUtil = new TestUtil(driver);
        loginPage = new LoginPage(driver); 
    }

    @Test(priority = 1)
    public void loginPageTitleTest() throws InterruptedException {
        String title = loginPage.validateLoginPageTitle();
        Assert.assertEquals(title, "Free CRM software for customer relationship management, sales, and support.");
     
    }

    @Test(priority = 2)
    public void crmLogoImageTest() throws InterruptedException {
    	boolean flag = loginPage.validateCRMImage();
    Assert.assertTrue(flag);
    }
    
    
    
    @Test(priority = 3)
    public void loginTest() throws InterruptedException {
        
        homePage = loginPage.login(props.getProperty("username"), props.getProperty("password"));
        testUtil.waitForTitle("CRMPRO");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
      
        
    }
}
