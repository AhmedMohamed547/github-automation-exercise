package com.automationExcercise.drivers;

import com.automationExcercise.utils.actions.AlertActions;
import com.automationExcercise.utils.actions.BrowserActions;
import com.automationExcercise.utils.actions.ElementActions;
import com.automationExcercise.utils.actions.FrameActions;
import com.automationExcercise.utils.dataReader.PropertyReader;
import com.automationExcercise.utils.logs.LogsManager;
import com.automationExcercise.validations.Validation;
import com.automationExcercise.validations.Verification;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ThreadGuard;

public class GUIDriver {
    private final  String browser = PropertyReader.getProperty("browserType");
    private  ThreadLocal<WebDriver> driverThreadLocal=new ThreadLocal<>();
    public GUIDriver(){
        Browser browserType = Browser.valueOf(browser.toUpperCase());
        LogsManager.info("Starting driver for browser:"+browserType);
        AbstractDriver abstractDriver = browserType.getDriverFactory();
        WebDriver driver = ThreadGuard.protect(abstractDriver.createDriver());
        driverThreadLocal.set(driver);
    }
    public ElementActions element(){
        return new ElementActions(get());
    }
    public BrowserActions browser(){
        return new BrowserActions(get());
    }
    public FrameActions frame(){
        return new FrameActions(get());
    }
    public AlertActions alert(){
        return new AlertActions(get());
    }
    public Validation validation(){
        return new Validation(get());
    }
    public Verification verification(){
        return new Verification(get());
    }
    public  WebDriver get(){
      return driverThreadLocal.get();
    }
    public  void quitDriver(){
        driverThreadLocal.get().quit();
    }
}
