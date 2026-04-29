package com.automationExcercise.utils.actions;

import com.automationExcercise.utils.WaitManager;
import com.automationExcercise.utils.logs.LogsManager;
import org.openqa.selenium.WebDriver;

public class AlertActions {
    private final WebDriver driver;
    private WaitManager waitmanager;

    public AlertActions(WebDriver driver) {
        this.driver = driver;
        this.waitmanager = new WaitManager(driver);
    }

    public void acceptAlert() {
        waitmanager.fluentWait().until(d ->
                {
                    try {
                        d.switchTo().alert().accept();
                        return true;
                    } catch (Exception e) {
                        LogsManager.error("Failed to accept alert:" , e.getMessage());
                        return false;
                    }
                }
        );
    }

    public void dismissAlert() {
        waitmanager.fluentWait().until(d ->
                {
                    try {
                        d.switchTo().alert().dismiss();
                        return true;
                    } catch (Exception e) {
                        LogsManager.error("Failed to dismiss alert:" , e.getMessage());
                        return false;
                    }
                }
        );
    }

    public String getAlertText() {
        waitmanager.fluentWait().until(d ->
        {
            try {
                String text = d.switchTo().alert().getText();
                return !text.isEmpty() ? text : null;
            } catch (Exception e) {
                LogsManager.error("Failed to get alert text:" + e.getMessage());
                return null;
            }
        });
        return "";
    }

    public void setAlertText(String text){
        waitmanager.fluentWait().until(d ->
        {
            try {
                d.switchTo().alert().sendKeys(text);
                return true;
            } catch (Exception e) {
                LogsManager.error("Failed to set alert text:" + e.getMessage());
                return false;
            }
        });
    }
}
