package com.automationExcercise.media;

import com.automationExcercise.utils.TimeManager;
import com.automationExcercise.utils.logs.LogsManager;
import com.automationExcercise.utils.report.AllureAttachmentManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;

public class ScreenshotsManager {
    public static final String SCREENSHOTS_PATH = "test-output/screenshots";

    // TAKE FULL PAGE SCREENSHOT
    public static void takeFullPageScreenshot(WebDriver driver , String screenshotName){
        try {
            // capture screenshot using TakeScreenshot
            File screenshotSrc = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            // save screenshot to a file if needed
            File screenshotFile = new File(SCREENSHOTS_PATH + screenshotName + "-" + TimeManager.getTimestamp() + ".png");
            FileUtils.copyFile(screenshotSrc,screenshotFile);
            AllureAttachmentManager.attachScreenshot(screenshotName,screenshotFile.getAbsolutePath());

            LogsManager.info("Capturing Screen Succeeded");
        }
        catch (Exception e){
            LogsManager.error("Failed to Capture Screenshot" + e.getMessage());
        }
    }
    // take a screenshot of a specific element
    public static void takeElementScreenshot(WebDriver driver , By elementSelector){
        try {
            // Highlight the element if needed (not implemented here)
            // capture screenshot using TakeScreenshot
            String araiName = driver.findElement(elementSelector).getAccessibleName();
            File screenshotSrc = driver.findElement(elementSelector).getScreenshotAs(OutputType.FILE);

            // save screenshot to a file if needed
            File screenshotFile = new File(SCREENSHOTS_PATH + araiName + "-" + TimeManager.getTimestamp() + ".png");
            FileUtils.copyFile(screenshotSrc,screenshotFile);

            LogsManager.info("Capturing Screen Succeeded");
        }
        catch (Exception e){
            LogsManager.error("Failed to Capture Element Screenshot" + e.getMessage());
        }
    }
}
