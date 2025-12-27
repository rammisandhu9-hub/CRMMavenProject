package com.crm.qa.pages;

import com.crm.qa.base.Testbase;

public class CasesPage extends Testbase{

	/*WebDriver driver;

    public CasesPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getCasesPageTitle() {
        return driver.getTitle();
    }
*/

}


/*package com.crm.qa.util;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TestUtil {

    public static long PAGE_LOAD_TIMEOUT = 30;
    public static long IMPLICIT_WAIT = 20;

    public WebDriver driver;
    public WebDriverWait wait;

   
    public TestUtil(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    	
    	public void switchToFrame() {
    		driver.switchTo().frame("mainpanel"); 
    		}
    	
    	public WebElement waitForVisible(By locator) {
    		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(500));
    		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    		}
    	// Wait for element to be clickable
    	public WebElement waitForClickable(By locator) {
    		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(300));
    		return wait.until(ExpectedConditions.elementToBeClickable(locator)); 
    		}
    	// Automatic Frame Wait + Switch 
    	public void waitAndSwitchToFrame(String mainpanel) {
    		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(200)); 
    		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(mainpanel));
    	}
    	public void waitForTitle(String expectedTitle) {
    	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    	    wait.until(ExpectedConditions.titleIs(expectedTitle));
    	}
}*/

   