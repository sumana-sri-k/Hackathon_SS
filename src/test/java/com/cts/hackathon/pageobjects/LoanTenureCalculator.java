package com.cts.hackathon.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.ArrayList;
import java.util.List;

public class LoanTenureCalculator extends BasePage {

    // Constructor to initialize WebDriver and page elements
    public LoanTenureCalculator(WebDriver driver){
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
        initializeTxtList(); // Initialize list of text input fields
        initializeLoanList(); // Initialize list of slider elements
    }

    // WebElement for loan amount input field
    @FindBy(id = "loanamount")
    WebElement txt_LoanAmount;

    // WebElement for EMI input field
    @FindBy(id = "loanemi")
    WebElement txt_EMI;

    //rate input field
    @FindBy(id = "loaninterest")
    WebElement txt_InterestRate;

    // WebElement for fees and charges input field
    @FindBy(id = "loanfees")
    WebElement txt_FeesAndCharge;

    // WebElement for loan amount slider
    @FindBy(id = "loanamountslider")
    WebElement slider_LoanAmount;

    // WebElement for EMI slider
    @FindBy(id = "loanemislider")
    WebElement slider_Emi;

    // WebElement for interest rate slider
    @FindBy(id = "loaninterestslider")
    WebElement slider_InterestRate;

    // WebElement for fees and charges slider
    @FindBy(id = "loanfeesslider")
    WebElement slider_FeesAndCharge;

    // List to store all text input fields
    List<WebElement> uiElements = new ArrayList<>();

    // List to store all slider elements
    List<WebElement> sliderValues = new ArrayList<>();

    // Method to initialize list of text input fields
    private void initializeTxtList() {
        uiElements.add(txt_LoanAmount);
        uiElements.add(txt_EMI);
        uiElements.add(txt_InterestRate);
        uiElements.add(txt_FeesAndCharge);
    }

    // Method to initialize list of slider elements
    public void initializeLoanList() {
        sliderValues.add(slider_LoanAmount);
        sliderValues.add(slider_Emi);
        sliderValues.add(slider_InterestRate);
        sliderValues.add(slider_FeesAndCharge);
    }

    // Instance of EMICalculator used for validation
    EMICalculator emiCalculatorNew = new EMICalculator(driver);

    // Method to validate presence of text input fields using EMICalculator
    public boolean validateLoanTenureTxtElements() {
        return emiCalculatorNew.validateTxtElement(uiElements);
    }

    // Method to validate presence of slider elements using EMICalculator
    public boolean validateLoanTenureSliderElements() {
        return emiCalculatorNew.validateSliderElement(sliderValues);
    }

}
