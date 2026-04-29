package com.automationExcercise.utils.report;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;

import static com.automationExcercise.utils.dataReader.PropertyReader.getProperty;

public class AllureConstants {

    public static final Path USER_DIR = Paths.get(getProperty("user.dir"), File.separator);
    public static final Path USER_HOME = Paths.get(getProperty("user.home"), File.separator);

    public static final Path RESULTS_FOLDER = Paths.get(String.valueOf(USER_DIR),"test-output","allure-results", File.separator);
    public static final Path REPORT_PATH = Paths.get(String.valueOf(USER_DIR),"test-output","reports", File.separator);// single report.html
    public static final Path FULL_REPORT_PATH = Paths.get(String.valueOf(USER_DIR),"test-output","full-report", File.separator);

    public static final Path HISTORY_FOLDER = Paths.get(FULL_REPORT_PATH.toString(),"history", File.separator);
    public static final Path RESULT_HISTORY_FOLDER = Paths.get(HISTORY_FOLDER.toString(),"history", File.separator);

    // Add these to AllureConstants.java if not already precise
    public static final Path PREVIOUS_HISTORY_FOLDER = FULL_REPORT_PATH.resolve("history");
    public static final Path CURRENT_RESULTS_HISTORY = RESULTS_FOLDER.resolve("history");

    public static final String INDEX_HTML = "index.html";
    public static final String REPORT_PREFIX = "AllureReport_"; // timestamp
    public static final String REPORT_EXTENSION = ".html";

    public static final String ALLURE_ZIP_BASE_URL = "http://repo.maven.apache.org/maven2/io/qameta/allure/allure-commandLine/";

    public static final Path EXTRACTION_DIR = Paths.get(String.valueOf(USER_HOME),".m2/repository/allure" , File.separator);

}
