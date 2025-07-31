package com.cts.miniproject.frameworkutils;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

public class ExcelWrite {

    // Method to write table data to an Excel file
    public static void writeToExcel(List<List<String>> tableData, String fileName) {
        // Create a new workbook
        Workbook workbook = new XSSFWorkbook();
        // Create a sheet named "EMI Table"
        Sheet sheet = workbook.createSheet("EMI Table");

        int rowCount = 0;
        // Iterate through each row of data
        for (List<String> rowData : tableData) {
            // Create a new row in the sheet
            Row row = sheet.createRow(rowCount++);
            int cellCount = 0;
            // Iterate through each cell value in the row
            for (String cellValue : rowData) {
                // Create a new cell and set its value
                Cell cell = row.createCell(cellCount++);
                cell.setCellValue(cellValue);
            }
        }

        // Write the workbook to the specified file
        try (FileOutputStream outputStream = new FileOutputStream(fileName)) {
            workbook.write(outputStream);
            workbook.close();
            // Print success message after writing
            System.out.println("Excel file written successfully: " + fileName);
        } catch (IOException e) {
            // Print stack trace if writing fails
            e.printStackTrace();
        }
    }
}
