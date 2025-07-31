package com.cts.miniproject.seleniumutils;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class KeyBoardActions {

    // Method to clear a text box using keyboard shortcuts
    public void clearTextBox(WebElement element){
        // Select all text in the element
        element.sendKeys(Keys.CONTROL + "A");
        // Delete the selected text
        element.sendKeys(Keys.DELETE);
    }

    // Method to scroll the page to bring the target element into view
    public void scrollToElement(WebDriver driver, WebElement targetElement){
        // Create Actions object for performing advanced user interactions
        Actions a = new Actions(driver);
        // Move to the target element (scrolls into view)
        a.moveToElement(targetElement);
    }

}
