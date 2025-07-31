package com.cts.miniproject.frameworkutils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class CommonUtil {

    // Method to get current date and time in 'yyyy-MM-dd-HH-mm-ss' format
    public static String getCurrentDate(){
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd-HH-mm-ss"));
    }

    // Method to pause execution for a specified number of seconds
    public static void sureWait(int seconds){
        try{
            // Convert seconds to milliseconds and pause the thread
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException e) {
            // Print exception message if sleep is interrupted
            System.out.println(e.getMessage());
        }
    }

}
