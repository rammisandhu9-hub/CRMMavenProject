package com.crm.qa.base;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.events.EventFiringDecorator;
import org.openqa.selenium.support.events.WebDriverListener;

import com.crm.qa.util.TestUtil;
import com.crm.qa.util.WebEventListener;

public class Testbase {

    public static WebDriver driver;
    public static Properties props;

    // Constructor (VERY IMPORTANT)
    public Testbase() {
        try {
            props = new Properties();
            FileInputStream fis = new FileInputStream(
                System.getProperty("user.dir")
                + "/src/main/java/com/crm/qa/config/configure.properties"
            );
            props.load(fis);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void initialization() {

        String browser = props.getProperty("browser");

        if (browser.equalsIgnoreCase("firefox")) {
            System.setProperty("webdriver.gecko.driver",
                    System.getProperty("user.dir") + "/drivers/geckodriver");
            driver = new FirefoxDriver();
        }

        // Event Listener (Selenium 4 way)
        WebDriverListener listener = new WebEventListener();
        driver = new EventFiringDecorator<>(listener).decorate(driver);

        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();

        driver.manage().timeouts().pageLoadTimeout(
                Duration.ofSeconds(TestUtil.PAGE_LOAD_TIMEOUT));
        driver.manage().timeouts().implicitlyWait(
                Duration.ofSeconds(TestUtil.IMPLICIT_WAIT));

        driver.get(props.getProperty("url"));
    }
}
