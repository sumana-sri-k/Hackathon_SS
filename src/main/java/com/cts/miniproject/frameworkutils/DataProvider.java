package com.cts.miniproject.frameworkutils;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;

public class DataProvider {

    // TestNG DataProvider method named "mp" to supply test data
    @org.testng.annotations.DataProvider(name="mp")
    public static String[][] getData(Method testMethod){
        // List to store all rows of test data
        ArrayList<String[]> allRowsTestData = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream("testdata/testdata.xlsx")) {
            // Create workbook from Excel file
            Workbook wb = WorkbookFactory.create(fis);
            // Get sheet named "Sheet1"
            Sheet s = wb.getSheet("Sheet1");
            // Get total number of rows with data
            int rowCount = s.getPhysicalNumberOfRows();

            // Loop through each row starting from second row (index 1)
            for (int r = 1; r < rowCount; r++) {
                Row eachRow = s.getRow(r);
                // Get number of cells in the current row
                int cellCount = eachRow.getPhysicalNumberOfCells();
                // Get test case name and run status from the row
                String tcn = eachRow.getCell(2).getStringCellValue().trim().replaceAll(" ", "").toLowerCase();
                String tcnrunStatus = eachRow.getCell(3).getStringCellValue();

                // Check if test case name matches method name and run status is "Y"
                if (tcn.equalsIgnoreCase(testMethod.getName().toLowerCase()) && tcnrunStatus.equalsIgnoreCase("Y")) {
                    // List to store cell data for the matching row
                    ArrayList<String> eachRow_allCellsData = new ArrayList<>();

                    // Loop through cells containing test data parameters
                    for (int eachCell = 4; eachCell < 4 + testMethod.getParameterCount(); eachCell++) {
                        String celldata = eachRow.getCell(eachCell).getStringCellValue();
                        eachRow_allCellsData.add(celldata);
                    }
                    // Add the row's data to the main list
                    allRowsTestData.add(eachRow_allCellsData.toArray(new String[0]));
                }
            }

        } catch (IOException e) {
            // Print exception message if file read fails
            System.out.println(e.getMessage());
        }

        // Return all collected test data as a 2D array
        return allRowsTestData.toArray(new String[0][0]);
    }
}
