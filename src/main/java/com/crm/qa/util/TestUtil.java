package com.crm.qa.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.crm.qa.base.Testbase;

public class TestUtil extends Testbase {

    public static long PAGE_LOAD_TIMEOUT = 30;
    public static long IMPLICIT_WAIT = 20;
    public static long EXPLICIT_WAIT = 30;

    public static String TESTDATA_SHEET_PATH = "/Users/rammi/Desktop/QA/Selenium_Workspace/MyMavenProject/CRMMavenProject/src/main/java/com/crm/qa/data/FreeCRMTestData.xlsx";

    public WebDriver driver;
    public WebDriverWait wait;

    static Workbook book;
    static Sheet sheet;

    public TestUtil(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(EXPLICIT_WAIT));
    }

    public void switchToFrame() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("mainpanel"));
    }
    
    public void waitForMilliseconds(long millis) {
        try {
            synchronized (driver) {
                driver.wait(millis);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    
    // Wait for page title
    public void waitForTitle(String expectedTitle) {
        wait.until(ExpectedConditions.titleIs(expectedTitle));
    }

    // Wait for a specific element to be visible (replace Thread.sleep)
    public void waitForElementToBeVisible(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    // Read test data from Excel
    public static Object[][] getTestData(String sheetName) throws EncryptedDocumentException, IOException {
        FileInputStream file = new FileInputStream(TESTDATA_SHEET_PATH);
        book = WorkbookFactory.create(file);
        sheet = book.getSheet(sheetName);

        Object[][] data = new Object[sheet.getLastRowNum()][sheet.getRow(0).getLastCellNum()];

        for (int i = 0; i < sheet.getLastRowNum(); i++) {
            for (int k = 0; k < sheet.getRow(0).getLastCellNum(); k++) {
                data[i][k] = sheet.getRow(i + 1).getCell(k) == null ? "" : sheet.getRow(i + 1).getCell(k).toString();
            }
        }

        return data;
    }

    // Take screenshot
    public static String SCREENSHOT_PATH = System.getProperty("user.dir") + "/screenshots/";
    
    public static void takeScreenshot(WebDriver driver, String testName) {
        File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        try {
            FileUtils.copyFile(srcFile, new File(SCREENSHOT_PATH + testName + ".png"));
            System.out.println("Screenshot taken: " + testName + ".png");
        } catch (IOException e) {
    }
        }
    }
