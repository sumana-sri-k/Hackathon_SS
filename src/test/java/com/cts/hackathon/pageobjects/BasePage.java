package com.cts.hackathon.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BasePage {
    // WebDriver instance for the page
    WebDriver driver;

    // Constructor to initialize WebDriver and page elements
    public BasePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this); // Initialize WebElements using PageFactory
    }

    // Locator for loan calculator dropdown menu
    @FindBy(id = "menu-item-dropdown-2696")
    WebElement dropdown_loanCalculatorDropDown;

    // Locator for loan calculator option inside dropdown
    @FindBy(xpath = "//li[@id='menu-item-2423']/a")
    WebElement btn_loanCalculatorOption;

    // Locator for car loan option
    @FindBy(xpath = "//li[@id='car-loan']/a")
    WebElement btn_carLoan;

    // Locator for home loan option
    @FindBy(xpath = "//li[@id='home-loan']/a")
    WebElement btn_homeLoan;

    // Locator for personal loan option
    @FindBy(xpath = "//li[@id='personal-loan']/a")
    WebElement btn_personalLoan;

    // Locator for loan amount calculator option
    @FindBy(xpath = "//li[@id='loan-amount-calc']/a[1]")
    WebElement btn_loanAmountCalculator;

    // Locator for loan tenure calculator option
    @FindBy(xpath = "//li[@id='loan-tenure-calc']/a[1]")
    WebElement btn_loanTenureCalculator;

    // Method to get the current page title
    public String getPageTitle(){
        return driver.getTitle();
    }

    // Method to open the loan calculator page via dropdown
    public void openingLoanCalculatorPage(){
        dropdown_loanCalculatorDropDown.click();
        btn_loanCalculatorOption.click();
    }

    // Method to navigate to loan amount calculator page
    public void clickLoanAmountCalculatorPage(){
        btn_loanAmountCalculator.click();
    }

    // Method to navigate to loan tenure calculator page
    public void clickLoanTenureCalculatorPage(){
        btn_loanTenureCalculator.click();
    }

    // Method to navigate to car loan page
    public void clickCarLoan(){
        btn_carLoan.click();
    }

    // Method to navigate to home loan page
    public void clickHomeLoan(){
        btn_homeLoan.click();
    }

    // Method to navigate to personal loan page
    public void clickPersonalLoan(){
        btn_personalLoan.click();
    }

}
