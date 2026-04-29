package com.automationExcercise.utils.report;

import com.automationExcercise.FileUtils;
import com.automationExcercise.utils.OSUtils;
import com.automationExcercise.utils.TerminalUtils;
import com.automationExcercise.utils.TimeManager;
import com.automationExcercise.utils.logs.LogsManager;

import java.io.File;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static com.automationExcercise.utils.dataReader.PropertyReader.getProperty;

public class AllureReportGenerator {
    // Generate Allure report
    //--single-file-generate single file report
    public static void generateReports(boolean isSingleFile){
        Path outputFolder = isSingleFile ? AllureConstants.REPORT_PATH : AllureConstants.FULL_REPORT_PATH;
        // Allure generate -o reports --single-file --clean
        List<String>command = new ArrayList<>(List.of(
                AllureBinaryManager.getExecutable().toString(),
                "generate",
                AllureConstants.RESULTS_FOLDER.toString(),
                "-o", outputFolder.toString(),
                "--clean"
        ));
        if (isSingleFile) command.add("--single-file");
        TerminalUtils.executeTerminalCommand(command.toArray(new String[1]));

    }

    // rename report file to AllureReport_timestamp.html
    public static String renameReport() {
        String newFileName = AllureConstants.REPORT_PREFIX + TimeManager.getTimestamp() + AllureConstants.REPORT_EXTENSION;
        FileUtils.renameFile(AllureConstants.REPORT_PATH.resolve(AllureConstants.INDEX_HTML).toString(), newFileName);
        return newFileName;
    }

    // open Allure report in browser
    public static void openReport(String reportFileName){
        if (!getProperty("executionType").toLowerCase().contains("local")) return;

        Path reportPath = AllureConstants.REPORT_PATH.resolve(reportFileName);
        switch (OSUtils.getCurrentOS()){
            case WINDOWS -> TerminalUtils.executeTerminalCommand("cmd.exe","/c", "start", reportPath.toString());
            case MAC, LINUX -> TerminalUtils.executeTerminalCommand("open",reportFileName.toString());
            default -> LogsManager.warn("Opening Allure Report is not supported on this OS.");
        }
    }

    //copy history folder to results folder
    public static void copyHistory() {
        try {
            File source = AllureConstants.PREVIOUS_HISTORY_FOLDER.toFile();
            File destination = AllureConstants.CURRENT_RESULTS_HISTORY.toFile();

            if (source.exists()) {
                // Use Apache Commons FileUtils (already in your project)
                org.apache.commons.io.FileUtils.copyDirectory(source, destination);
                LogsManager.info("Previous history copied to allure-results.");
            } else {
                LogsManager.warn("No previous history found to copy.");
            }
        } catch (Exception e) {
            LogsManager.error("Error copying Allure history:", e.getMessage());
        }
    }
}
