package com.cts.hackathon.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PersonalLoan extends BasePage {

    // Constructor to initialize WebDriver and page elements
    public PersonalLoan(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // WebElement for personal loan page label
    @FindBy(xpath = "//div[@id='emicalculatorinnerform']/div[1]/label")
    WebElement txt_personalLoan;

    // Method to verify personal loan page by returning label text
    public String verifyPersonalLoanPage(){
        return txt_personalLoan.getText();
    }

}
