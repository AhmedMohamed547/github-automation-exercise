package com.automationExcercise.tests;

import com.automationExcercise.drivers.GUIDriver;
import com.automationExcercise.drivers.WebDriverProvider;
import com.automationExcercise.utils.dataReader.JsonReader;
import org.openqa.selenium.WebDriver;

public class BaseTest implements WebDriverProvider {
    protected GUIDriver driver;
    protected JsonReader testData;

    @Override
    public WebDriver getWebDriver(){
        return driver.get();
    }
}
