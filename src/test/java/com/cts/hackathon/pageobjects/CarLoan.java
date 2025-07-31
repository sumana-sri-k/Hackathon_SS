package com.cts.hackathon.pageobjects;

import com.cts.miniproject.frameworkutils.CommonUtil;
import com.cts.miniproject.seleniumutils.KeyBoardActions;
import com.cts.miniproject.seleniumutils.Wait;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CarLoan extends BasePage {

    // Constructor to initialize WebDriver and page elements
    public CarLoan(WebDriver driver){
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Locator for car loan amount input field
    @FindBy(id = "loanamount")
    WebElement txt_carLoanAmount;

    // Locator for interest rate input field
    @FindBy(id = "loaninterest")
    WebElement txt_Interest;

    // Locator for loan tenure input field
    @FindBy(id = "loanterm")
    WebElement txt_loanTenure;

    // Locator for year 2025 button
    @FindBy(id = "year2025")
    WebElement btn_year2025;

    // Locator for scroll point element (used for scrolling)
    @FindBy(id = "yearheader")
    WebElement displaytxt_scrollPoint;

    // Locator for July 2025 principal amount cell
    @FindBy(xpath = "//*[@id='monthyear2025']/td/div/table/tbody/tr[1]/td[2]")
    WebElement displaytxt_JulyPrinciple;

    // Locator for July 2025 interest amount cell
    @FindBy(xpath = "//*[@id='monthyear2025']/td/div/table/tbody/tr[1]/td[3]")
    WebElement displaytxt_JulyInterest;

    // Locator for year selection button
    @FindBy(xpath = "//input[@id='loanyears']/..")
    WebElement btn_yearButton;

    // Locator for car loan label text
    @FindBy(xpath = "//div[@id='emicalculatorinnerform']/div[1]/label")
    WebElement txt_carLoan;

    // Locator for calculated EMI amount
    @FindBy(xpath = "//div[@id='emiamount']/p/span")
    WebElement txt_EMI;

    // Instance of keyboard actions utility
    KeyBoardActions keyBoardActions = new KeyBoardActions();

    // Method to set car loan amount
    public void setLoanAmount(String carLoanAmount) {
        Wait.waitForVisibility(txt_carLoanAmount);
        txt_carLoanAmount.click();
        keyBoardActions.clearTextBox(txt_carLoanAmount);
        txt_carLoanAmount.sendKeys(carLoanAmount);
    }

    // Method to set interest rate
    public void setInterest(String carLoanInterest){
        Wait.waitForVisibility(txt_Interest);
        txt_Interest.click();
        keyBoardActions.clearTextBox(txt_Interest);
        txt_Interest.sendKeys(carLoanInterest);
    }

    // Method to set loan tenure
    public void setLoanTenure(String carLoanTenure){
        Wait.waitForVisibility(txt_loanTenure);
        txt_loanTenure.click();
        keyBoardActions.clearTextBox(txt_loanTenure);
        txt_loanTenure.sendKeys(carLoanTenure);
    }

    // Method to click the year selection button
    public void clickYearButton(){
        btn_yearButton.click();
    }

    // Method to select year 2025 from the calendar
    public void clickYear2025(){
        KeyBoardActions keyBoardActions = new KeyBoardActions();
        btn_yearButton.click();
        CommonUtil.sureWait(2);
        Wait.waitForClickability(btn_year2025);
        btn_year2025.click();
    }

    // Method to get the principal amount for July 2025
    public String getPrincipleAmount(){
        Wait.waitForVisibility(displaytxt_JulyPrinciple);
        return displaytxt_JulyPrinciple.getText();
    }

    // Method to get the interest amount for July 2025
    public String getInterestAmount(){
        Wait.waitForVisibility(displaytxt_JulyInterest);
        return displaytxt_JulyInterest.getText();
    }

    // Method to verify car loan page label
    public String verifyCarLoanPage(){
        return txt_carLoan.getText();
    }

    // Method to verify calculated EMI value
    public String verifyCalculation(){
        return txt_EMI.getText();
    }
}
