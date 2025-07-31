package com.cts.miniproject.browserutils;

import com.cts.miniproject.seleniumutils.Wait;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.URL;
import java.time.Duration;

public class BrowserFactory {

    // WebDriver instance shared across methods
    public static WebDriver driver;

    // Method to launch browser and open URL
    public static WebDriver getBrowser(String browserName, String url){
        switch(browserName.intern().toLowerCase()){
            case "chrome":
                driver=new ChromeDriver();// Launch Chrome
                break;
            case "edge":
                driver=new EdgeDriver();// Launch Edge
                break;
            default:
                ChromeOptions co=new ChromeOptions();// Default to headless Chrome
                co.addArguments("--headless");
                driver=new ChromeDriver(co);
        }
        driver.manage().window().maximize();// Maximize browser window
        Wait w=new Wait();
        Wait.implicitlyWait(driver,3);// Apply implicit wait
        driver.get(url);// Navigate to URL
        return driver;
    }

    // Overloaded method to launch browser without opening URL
    public static WebDriver getBrowser(String browserName){
        switch(browserName.intern().toLowerCase()){
            case "chrome":
                driver=new ChromeDriver();
                break;
            case "edge":
                driver=new EdgeDriver();
                break;
            default:
                ChromeOptions co=new ChromeOptions();
                co.addArguments("--headless");
                driver=new ChromeDriver(co);
        }
        driver.manage().window().maximize();
        Wait w=new Wait();
        Wait.implicitlyWait(driver,3);
        return driver;
    }

    // Method to return current WebDriver instance
    public static WebDriver getBrowser() throws NullPointerException{
        return driver;
    }

    // Method to open a URL in the current browser
    public static void openurl(String url){

        driver.get(url);
    }

    // Method to run browser locally with implicit wait
    public static WebDriver runLocal(String browserName){
        switch(browserName.intern().toLowerCase()){
            case "chrome":
                driver=new ChromeDriver();
                break;
            case "edge":
                driver=new EdgeDriver();
                break;

        }
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        return driver;

    }

    // Method to run browser remotely using Selenium Grid
    public static WebDriver runRemote(String browserName,String ip) throws Exception{
        DesiredCapabilities ds=new DesiredCapabilities();
        ds.setBrowserName(browserName);
        switch(browserName.intern().toLowerCase()){
            case "chrome":
                driver=new RemoteWebDriver(new URL(ip+"/wd/hub"), ds);
                break;
            case "edge":
                driver=new EdgeDriver();// Edge not configured for remote here
                break;

        }
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        //driver.get(urlapp);
        return driver;

    }

    // Method to choose between local and remote execution based on config
    public static WebDriver getBrowser(String browserName,String wr,String hip) throws Exception {
        switch(wr.intern().toLowerCase()){
            case "cloud":
                driver=runRemote(browserName,hip);// Run on remote hub
                break;
            default:
                driver=runLocal(browserName);// Run locally
        }
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        return driver;
    }

}
