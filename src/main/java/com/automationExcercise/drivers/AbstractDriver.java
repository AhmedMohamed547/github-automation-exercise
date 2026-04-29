package com.automationExcercise.drivers;

import com.automationExcercise.utils.dataReader.PropertyReader;
import org.openqa.selenium.WebDriver;

import java.io.File;

public abstract class AbstractDriver {
    protected final String remoteHost = PropertyReader.getProperty("remoteHost");
    protected final String portHost = PropertyReader.getProperty("remotePort");
    protected File haramBlurExtension = new File("src/main/resources/extensions/HaramBlur.crx");
    protected String downloadsPath = System.getProperty("user.dir") + "\\src\\test\\resources\\downloads";
    public abstract WebDriver createDriver();
}
