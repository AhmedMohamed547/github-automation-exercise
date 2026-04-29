package com.automationExcercise.utils.actions;

import com.automationExcercise.utils.WaitManager;
import com.automationExcercise.utils.logs.LogsManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;

public class BrowserActions {
    private final WebDriver driver;
    private WaitManager waitManager;
    public BrowserActions(WebDriver driver){
        this.driver=driver;
        this.waitManager=new WaitManager(driver);
    }
    public void maximizeWindow(){
        driver.manage().window().maximize();
    }
    public String getCurrentUrl(){
        String url = driver.getCurrentUrl();
        LogsManager.info("Current URL:" + url);
        return url;
    }
    //navigate to a specific url
    public void navigateTo(String url){
        driver.get(url);
        LogsManager.info("Navigated to URL:" + url);
    }
    public void refreshPage(String url){
        driver.navigate().refresh();
    }
    public void closeCurrentWindow(String url){
        driver.close();
    }
    public void openNewWindow(){
        driver.switchTo().newWindow(WindowType.WINDOW);
    }
    //close extension tab
    public void closeExtensionTab() { // no usages
        String currentWindowHandle = driver.getWindowHandle();
        waitManager.fluentWait().until(
                 d -> d.getWindowHandles().size() > 1 //wait until extension tab is opened
        );
        driver.switchTo().window(driver.getWindowHandles().toArray()[1].toString());
        driver.close();
        driver.switchTo().window(currentWindowHandle); //switch back to the main window
        LogsManager.info("Extension tab closed");
    }
}
