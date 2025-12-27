package com.crm.qa.util;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.events.WebDriverListener;

public class WebEventListener implements WebDriverListener {

    @Override
    public void beforeClick(WebElement element) {
        System.out.println("Trying to click on: " + element);
    }

    @Override
    public void afterClick(WebElement element) {
        System.out.println("Clicked on: " + element);
    }

    @Override
    public void beforeGetText(WebElement element) {
        System.out.println("Getting text from: " + element);
    }

    // Selenium 4 correct signature
    

    public void afterGetText(WebElement element, WebDriver driver, String text) {
        System.out.println("Got text: " + text + " from element: " + element);
    }

    @Override
    public void beforeSendKeys(WebElement element, CharSequence... keysToSend) {
        System.out.println("Sending keys: " + String.join("", keysToSend) + " to element: " + element);
    }

   
    public void afterSendKeys(WebElement element, WebDriver driver, CharSequence... keysToSend) {
        System.out.println("Sent keys: " + String.join("", keysToSend) + " to element: " + element);
    }

    
    public void onError(Object target, WebDriver driver, Throwable throwable) {
        System.out.println("Exception occurred: " + throwable);
    }
}
