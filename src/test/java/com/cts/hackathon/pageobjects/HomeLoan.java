package com.cts.hackathon.pageobjects;

import com.cts.miniproject.frameworkutils.ExcelWrite;
import com.cts.miniproject.seleniumutils.KeyBoardActions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.ArrayList;
import java.util.List;

public class HomeLoan extends BasePage {

    // Constructor to initialize WebDriver and page elements
    public HomeLoan(WebDriver driver){
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver, this);
    }

    // WebElement for home loan amount input field
    @FindBy(id = "loanamount")
    WebElement txt_homeLoanAmount;

    // WebElement for interest rate input field
    @FindBy(id = "loaninterest")
    WebElement txt_interestRate;

    // WebElement for loan tenure input field
    @FindBy(id = "loanterm")
    WebElement txt_loanTenure;

    // WebElement for year selection button
    @FindBy(xpath = "//input[@id='loanyears']/..")
    WebElement btn_year;

    // List of WebElements representing rows in the yearly EMI payment table
    @FindBy(xpath = "//div[@id='emipaymenttable']/table/tbody/tr[@class='row no-margin yearlypaymentdetails']")
    List<WebElement> displaytxt_yearTableRows;

    // WebElement for verifying home loan page label
    @FindBy(xpath = "//div[@id='emicalculatorinnerform']/div[1]/label")
    WebElement txt_homeLoan;

    // WebElement for year 2025 button
    @FindBy(id="year2025")
    WebElement btn_year2025;

    // Method to verify the home loan page by returning label text
    public String verifyHomeLoanPage(){
        return txt_homeLoan.getText();
    }

    // Instance of keyboard actions utility
    KeyBoardActions keyBoardActions = new KeyBoardActions();

    // Method to set home loan amount
    public void setHomeLoanAmount(String homeLoanAmount){
        keyBoardActions.clearTextBox(txt_homeLoanAmount);
        txt_homeLoanAmount.sendKeys(homeLoanAmount);
    }

    // Method to set interest rate
    public void setInterestRate(String interestRate){
        keyBoardActions.clearTextBox(txt_interestRate);
        txt_interestRate.sendKeys(interestRate);
    }

    // Method to set loan tenure
    public void setLoanTenure(String interestRate) {
        keyBoardActions.clearTextBox(txt_loanTenure);
        txt_loanTenure.sendKeys(interestRate);
    }

    // Method to click on year selection button
    public void clickYear() {
        btn_year.click();
    }

    // Method to check if year 2025 button is enabled
    public boolean checkTable(){
        return btn_year2025.isEnabled();
    }

    // Method to get number of rows in the yearly EMI table
    public int noOfRows(){
        return displaytxt_yearTableRows.size();
    }

    // Method to extract table data and write it to an Excel file
    public boolean printYearTableData() {
        try {
            List<List<String>> tableData = new ArrayList<>();

            // Loop through each row in the table
            for (int i = 0; i < displaytxt_yearTableRows.size(); i++) {
                WebElement row = displaytxt_yearTableRows.get(i);
                List<WebElement> cells = row.findElements(By.tagName("td"));
                List<String> rowData = new ArrayList<>();

                // Loop through each cell in the row
                for (int j = 0; j < cells.size(); j++) {
                    WebElement cell = cells.get(j);
                    String cellValue = cell.getText().trim();
                    rowData.add(cellValue);
                }

                // Add row data to table data
                tableData.add(rowData);
            }

            // Write the extracted table data to Excel
            ExcelWrite.writeToExcel(tableData, "EMI_Yearly_Table.xlsx");
            return true;
        }
        catch(Exception e){
            e.printStackTrace();
            return false;
        }
    }

}
