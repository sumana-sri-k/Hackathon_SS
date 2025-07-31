package com.cts.miniproject.seleniumutils;

import com.cts.miniproject.frameworkutils.CommonUtil;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;

import java.io.File;

public class ScreenShotUtil {

    // Method to take a screenshot of a specific WebElement
    public static void takeScreenShot(WebElement element){
        // Cast the element to TakesScreenshot
        TakesScreenshot tss = (TakesScreenshot) element;
        // Capture screenshot as a file
        File src = tss.getScreenshotAs(OutputType.FILE);
        // Define destination file path with timestamp
        File dest = new File("screenshots/" + CommonUtil.getCurrentDate() + ".png");
        try {
            // Copy screenshot to destination
            FileUtils.copyFile(src, dest);
        } catch (Exception e) {
            // Handle exception silently
        }
    }

    // Method to take a screenshot of the entire browser window
    public static void takeScreenShot(WebDriver driver){
        // Cast the driver to TakesScreenshot
        TakesScreenshot tss = (TakesScreenshot) driver;
        // Capture screenshot as a file
        File src = tss.getScreenshotAs(OutputType.FILE);
        // Define destination file path with timestamp
        File dest = new File("screenshots/" + CommonUtil.getCurrentDate() + ".png");
        try {
            // Copy screenshot to destination
            FileUtils.copyFile(src, dest);
        } catch (Exception e) {
            // Handle exception silently
        }
    }

    // Method to take a screenshot using SearchContext (can be WebDriver or WebElement)
    public static void takeScreenShot(SearchContext context){
        // Cast the context to TakesScreenshot
        TakesScreenshot tss = (TakesScreenshot) context;
        // Capture screenshot as a file
        File src = tss.getScreenshotAs(OutputType.FILE);
        // Define destination file path with timestamp
        File dest = new File("screenshots/" + CommonUtil.getCurrentDate() + ".png");
        try {
            // Copy screenshot to destination
            FileUtils.copyFile(src, dest);
        } catch (Exception e) {
            // Handle exception silently
        }
    }

    // Method to take a screenshot and return the name (custom name not used in file path)
    public static String takeScreenShot(WebDriver driver, String name) {
        // Cast the driver to TakesScreenshot
        TakesScreenshot tss = (TakesScreenshot) driver;
        // Capture screenshot as a file
        File src = tss.getScreenshotAs(OutputType.FILE);
        // Define destination file path with timestamp
        File dest = new File("screenshots/" + CommonUtil.getCurrentDate() + ".png");
        // Rename source file to destination
        src.renameTo(dest);
        // Return the provided name (not used in file naming)
        return name;
    }
}
