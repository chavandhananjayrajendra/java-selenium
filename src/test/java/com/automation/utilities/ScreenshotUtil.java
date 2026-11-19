package com.automation.utilities;


import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenshotUtil {

    public static String captureScreenshot(
            WebDriver driver, String testName) {

        try {
            // Create screenshots folder
            Files.createDirectories(Paths.get("screenshots"));

            // Generate unique filename
            String timestamp = LocalDateTime.now().format(
                    DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")
            );

            String filePath = "screenshots/"
                    + testName + "_" + timestamp + ".png";

            // Capture screenshot
            File source = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            // Save screenshot
            Files.copy(source.toPath(), Paths.get(filePath));

            return new File(filePath).getAbsolutePath();

        } catch (IOException e) {
            throw new RuntimeException("Screenshot capture failed", e);
        }
    }
}
