package com.crm.qa.pages;

import org.openqa.selenium.WebDriver;

import com.crm.qa.base.Testbase;

public class DealsPage extends Testbase {

	WebDriver driver;

    public DealsPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getDealsPageTitle() {
        return driver.getTitle();
    }

}
