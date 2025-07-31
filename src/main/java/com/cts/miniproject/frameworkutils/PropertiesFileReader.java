package com.cts.miniproject.frameworkutils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class PropertiesFileReader {

    // Method to read a property value from a .properties file
    public static String getPropertyValue(String filename, String key) throws FileNotFoundException {
        // Construct the full path to the properties file
        String filepath = "testdata/" + filename + ".properties";

        // Try-with-resources to open the file input stream
        try (FileInputStream fis = new FileInputStream(filepath)) {
            // Create a Properties object
            Properties p = new Properties();
            // Load properties from the file
            p.load(fis);
            // Return the value for the specified key
            return p.getProperty(key);
        } catch (IOException e) {
            // Print stack trace if file read fails
            e.printStackTrace();
        }

        // Return null if key is not found or an error occurs
        return null;
    }
}
