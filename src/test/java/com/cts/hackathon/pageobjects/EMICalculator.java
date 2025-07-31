package com.cts.hackathon.pageobjects;

import com.cts.miniproject.frameworkutils.CommonUtil;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.ArrayList;
import java.util.List;

public class EMICalculator extends BasePage {

    // Constructor to initialize WebDriver and page elements
    public EMICalculator(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Input field for loan amount
    @FindBy(id = "loanamount")
    WebElement txt_EMICalcLoanAmount;

    // Input field for interest rate
    @FindBy(id = "loaninterest")
    WebElement txt_InterestRate;

    // Input field for loan tenure
    WebElement txt_LoanTenure;

    // Input field for fees and charges
    @FindBy(id = "loanfees")
    WebElement txt_FeesAndCharge;

    // Slider for loan amount
    @FindBy(id = "loanamountslider")
    WebElement slider_EMICalcLoanAmount;

    // Slider for interest rate
    @FindBy(id = "loaninterestslider")
    WebElement slider_InterestRate;

    // Slider for loan tenure
    @FindBy(id = "loantermslider")
    WebElement slider_LoanTenure;

    // Slider for fees and charges
    @FindBy(id = "loanfeesslider")
    WebElement slider_FeesAndCharge;

    // Button to switch to monthly view
    @FindBy(xpath = "//div[@class='btn-group btn-group-toggle']/label[@class = 'btn btn-secondary']")
    WebElement btn_Month;

    // List of values displayed before clicking the slider
    @FindBy(xpath = "//div[@id = 'loantermsteps']/span/span")
    List<WebElement> displayTxt_preClickSliderValues;

    // List of values displayed after clicking the slider
    @FindBy(xpath = "//div[@id = 'loantermsteps']/span/span")
    List<WebElement> displayTxt_postClickSliderValues;

    // Dropdown menu for loan calculator
    @FindBy(id = "menu-item-dropdown-2696")
    WebElement dropdown_loanCalculatorDropDown;

    // Option to open loan calculator page
    @FindBy(xpath = "//li[@id='menu-item-2423']/a")
    WebElement btn_loanCalculatorOption;

    // List to hold all text input elements
    List<WebElement> txtElements = new ArrayList<>();

    // List to hold all slider elements
    List<WebElement> sliderElements = new ArrayList<>();

    // Method to initialize text input elements list
    public void initializeTxtElementList() {
        txtElements.add(txt_EMICalcLoanAmount);
        txtElements.add(txt_InterestRate);
        txtElements.add(txt_LoanTenure);
        txtElements.add(txt_FeesAndCharge);
    }

    // Method to initialize slider elements list
    public void initializeSliderElementList() {
        sliderElements.add(slider_EMICalcLoanAmount);
        sliderElements.add(slider_InterestRate);
        sliderElements.add(slider_LoanTenure);
        sliderElements.add(slider_FeesAndCharge);
    }

    // Method to validate visibility and enablement of text input elements
    public boolean validateTxtElement(List<WebElement> elements) {
        boolean allValid = true;

        for (WebElement element : elements) {
            if (element == null) {
                String elementName = element.getText();
                System.out.println(elementName + " Element does not exist.");
                allValid = false;
            } else {
                boolean result = element.isDisplayed() && element.isEnabled();
                if (!result) {
                    allValid = false;
                }
            }
        }
        return allValid;
    }

    // Method to validate visibility and enablement of slider elements
    public boolean validateSliderElement(List<WebElement> elements) {
        boolean allValid = true;

        for (WebElement element : elements) {
            if (element == null) {
                String elementName = element.getText();
                System.out.println(elementName + " Element does not exist.");
                allValid = false;
            } else {
                boolean result = element.isDisplayed() && element.isEnabled();
                if (!result) {
                    allValid = false;
                }
            }
        }
        return allValid;
    }

    // Method to validate all EMI calculator text input elements
    public boolean validateEmiTxtElements() {
        return validateTxtElement(txtElements);
    }

    // Method to validate all EMI calculator slider elements
    public boolean validateEmiSliderElements() {
        return validateSliderElement(sliderElements);
    }

    // Method to open the loan calculator page
    public void openingLoanCalculatorPage() {
        dropdown_loanCalculatorDropDown.click();
        btn_loanCalculatorOption.click();
    }

    // Method to compare slider value before and after clicking the month button
    public boolean compareChangeInSlider() {
        String preVal = displayTxt_preClickSliderValues.get(1).getText();
        btn_Month.click();
        CommonUtil.sureWait(2);
        String postVal = displayTxt_postClickSliderValues.get(1).getText();
        if (preVal.equalsIgnoreCase(postVal)) {
            return false;
        }
        return true;
    }
}
