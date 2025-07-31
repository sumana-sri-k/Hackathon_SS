package com.cts.hackathon.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.ArrayList;
import java.util.List;

public class LoanAmountCalculator extends BasePage {

    // Constructor to initialize WebDriver and page elements
    public LoanAmountCalculator(WebDriver driver){
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver, this);
        initializeUItxtList(); // Initialize list of text input fields
        initializeUISliderList(); // Initialize list of slider elements
    }

    // WebElement for EMI input field
    @FindBy(id = "loanemi")
    WebElement txt_EMI;

    // WebElement for interest rate input field
    @FindBy(id = "loaninterest")
    WebElement txt_InterestRate;

    // WebElement for loan tenure input field
    @FindBy(id = "loanterm")
    WebElement txt_LoanTenure;

    // WebElement for fees and charges input field
    @FindBy(id = "loanfees")
    WebElement txt_FeesAndCharge;

    // WebElement for EMI slider
    @FindBy(id = "loanemislider")
    WebElement slider_EMI;

    // WebElement for interest rate slider
    @FindBy(id = "loaninterestslider")
    WebElement slider_InterestRate;

    // WebElement for loan tenure slider
    @FindBy(id = "loantermslider")
    WebElement slider_LoanTenure;

    // WebElement for fees and charges slider
    @FindBy(id = "loanfeesslider")
    WebElement slider_FeesAndCharge;

    // List to store all text input fields
    List<WebElement> uiElements = new ArrayList<>();

    // List to store all slider elements
    List<WebElement> sliderValues = new ArrayList<>();

    // Method to initialize list of text input fields
    private void initializeUItxtList() {
        uiElements.add(txt_EMI);
        uiElements.add(txt_InterestRate);
        uiElements.add(txt_LoanTenure);
        uiElements.add(txt_FeesAndCharge);
    }

    // Method to initialize list of slider elements
    public void initializeUISliderList() {
        sliderValues.add(slider_EMI);
        sliderValues.add(slider_InterestRate);
        sliderValues.add(slider_LoanTenure);
        sliderValues.add(slider_FeesAndCharge);
    }

    // Method to validate presence of text input fields using EMICalculator class
    public boolean validateLoanAmountTxtElements() {
        EMICalculator emiCalculatorNew = new EMICalculator(driver);
        return emiCalculatorNew.validateTxtElement(uiElements);
    }

    // Method to validate presence of slider elements using EMICalculator class
    public boolean validateLoanAmountSliderElements() {
        EMICalculator emiCalculatorNew = new EMICalculator(driver);
        return emiCalculatorNew.validateSliderElement(sliderValues);
    }

}
