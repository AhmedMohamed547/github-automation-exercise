package com.automationExcercise.listeners;

import com.automationExcercise.FileUtils;
import com.automationExcercise.drivers.UITest;
import com.automationExcercise.drivers.WebDriverProvider;
import com.automationExcercise.media.ScreenRecordManager;
import com.automationExcercise.media.ScreenshotsManager;
import com.automationExcercise.utils.dataReader.PropertyReader;
import com.automationExcercise.utils.logs.LogsManager;
import com.automationExcercise.utils.report.AllureAttachmentManager;
import com.automationExcercise.utils.report.AllureConstants;
import com.automationExcercise.utils.report.AllureEnvironmentManager;
import com.automationExcercise.utils.report.AllureReportGenerator;
import com.automationExcercise.validations.Validation;
import org.openqa.selenium.WebDriver;
import org.testng.*;

import java.io.File;


public class TestNGListeners implements IExecutionListener, IInvokedMethodListener, ITestListener{
    public void onExecutionStart() {
        LogsManager.info("Test Execution started");
        cleanTestOutputDirectories();
        LogsManager.info("Directories cleaned");
        createTestOutputDirectories();
        LogsManager.info("Directories created");
        PropertyReader.loadProperties();
        LogsManager.info("Properties loaded");
        AllureEnvironmentManager.setEnvironmentVariables();
        LogsManager.info("Allure environment set");
    }

    public void onExecutionFinish() {
        AllureReportGenerator.copyHistory();
        AllureReportGenerator.generateReports(false);
        AllureReportGenerator.generateReports(true);
        AllureReportGenerator.openReport(AllureReportGenerator.renameReport());
        LogsManager.info("Test Execution Finished");
    }

    public void beforeInvocation(IInvokedMethod method, ITestResult testResult) {
        if (method.isTestMethod()){
            if (testResult.getInstance()instanceof UITest) {

                ScreenRecordManager.startRecording();
            }
            LogsManager.info("Test Case"+ testResult.getName()+ "started");
        }
    }

    public void afterInvocation(IInvokedMethod method, ITestResult testResult) {
        WebDriver driver=null;
        if (method.isTestMethod()) {
            if (testResult.getInstance()instanceof UITest) {
                ScreenRecordManager.stopRecording(testResult.getName());
                if (testResult.getInstance() instanceof WebDriverProvider provider)
                    driver = provider.getWebDriver();//initialize driver from webDriverProvider
                switch (testResult.getStatus()) {
                    case ITestResult.SUCCESS ->
                            ScreenshotsManager.takeFullPageScreenshot(driver, "passed-" + testResult.getName());
                    case ITestResult.FAILURE ->
                            ScreenshotsManager.takeFullPageScreenshot(driver, "failed-" + testResult.getName());
                    case ITestResult.SKIP ->
                            ScreenshotsManager.takeFullPageScreenshot(driver, "skipped-" + testResult.getName());
                }
                AllureAttachmentManager.attachRecords(testResult.getName());
            }
            Validation.assertAll(testResult);
            AllureAttachmentManager.attachLogs();
        }
    }

    public void onTestSuccess(ITestResult result) {
        LogsManager.info("Test Case"+ result.getName()+ "passed");
    }

    public void onTestFailure(ITestResult result) {
        LogsManager.info("Test Case"+ result.getName()+ "failed");
    }

    public void onTestSkipped(ITestResult result) {
        LogsManager.info("Test Case"+ result.getName()+ "skipped");
    }
    private void cleanTestOutputDirectories() {
        // Logic to clean test output directories
        FileUtils.cleanDirectory(AllureConstants.RESULTS_FOLDER.toFile());
        FileUtils.cleanDirectory(new File(ScreenshotsManager.SCREENSHOTS_PATH));
        FileUtils.forceDelete(new File(ScreenRecordManager.RECORDINGS_PATH + File.separator + "logs.log"));
    }

    private void createTestOutputDirectories() {
        // Logic to create test output directories
        FileUtils.createDirectory(ScreenshotsManager.SCREENSHOTS_PATH);
        FileUtils.createDirectory(ScreenRecordManager.RECORDINGS_PATH);
        // You might also want to add LogsManager.LOGS_PATH here if it's not handled
    }

}


