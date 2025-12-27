package com.crm.qa.testcases;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.crm.qa.base.Testbase;
import com.crm.qa.pages.ContactsPage;
import com.crm.qa.pages.HomePage;
import com.crm.qa.pages.LoginPage;
import com.crm.qa.util.TestUtil;

public class HomePageTest extends Testbase {

    LoginPage loginPage;
    HomePage homePage;
    TestUtil testUtil;
    ContactsPage contactsPage;

    public HomePageTest() {
        super();
    }

    @BeforeMethod
    public void setUp() {
        initialization(); 
        testUtil = new TestUtil(driver);
        contactsPage = new ContactsPage(driver);
        loginPage = new LoginPage(driver); 
        homePage = loginPage.login(props.getProperty("username"), props.getProperty("password"));
        
        // wait for title
        testUtil.waitForTitle("CRMPRO");
        
        // switch to frame
        testUtil.switchToFrame();
        
        // wait for username label to appear
        testUtil.waitForElementToBeVisible(homePage.getUserNameLabel());
    }

    @Test(priority = 1)
    public void getHomePageTitle()  {
        String homePagetitle = homePage.getHomePageTitle();
        Assert.assertEquals(homePagetitle, "CRMPRO","Home Page title not matched");
    }

    @Test(priority = 2)
    public void verifyUserNameTest() {
        Assert.assertTrue(homePage.VerifyCorrectUserName());
    }

    @Test(priority = 3)
    public void verifyContactsPage() {
        contactsPage = homePage.clickOnContactsLink();
    }

    @Test(priority = 4)
    public void verifyDealsPage()  {
        homePage.clickOnDealsLink();
    }

    @Test(priority = 5)
    public void verifyTasksPage()  {
        homePage.clickOnTasksLink();
    }

    @Test(priority = 6)
    public void verifyCasesPage()  {
        homePage.clickOnCasesLink();
    }

    @Test(priority = 7)
    public void verifyCallPage() {
        homePage.clickOnCallLink();
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
