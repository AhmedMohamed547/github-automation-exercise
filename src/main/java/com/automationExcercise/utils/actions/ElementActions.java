package com.automationExcercise.utils.actions;

import com.automationExcercise.utils.WaitManager;
import com.automationExcercise.utils.logs.LogsManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import java.io.File;

public class ElementActions {
    private final WebDriver driver;
    private WaitManager waitManager;
    public ElementActions(WebDriver driver){
        this.driver=driver;
        this.waitManager =new WaitManager(driver);
    }
    //clicking
    public ElementActions click(By locator){
        waitManager.fluentWait().until(d ->
                {
                    try {
                        WebElement element=d.findElement(locator);
                        scrollToElementJS(locator);
                        element.click();
                        LogsManager.info("Clicked on element:" + locator);
                        return true;
                    }
                    catch (Exception e){
                        return false;
                    }
                }
                );
        return this;
    }
    //typing
    public ElementActions typing(By locator,String text){
        waitManager.fluentWait().until(d ->
                {
                    try {
                        WebElement element=d.findElement(locator);
                        scrollToElementJS(locator);
                        element.sendKeys(text);
                        LogsManager.info("Typed text '"+ text +"'into element"+locator);
                        return true;
                    }
                    catch (Exception e){
                        return false;
                    }
                }
        );
    return this;
    }
    //getting text
    public String getText(By locator){
        return waitManager.fluentWait().until(d ->
                {
                    try {
                        WebElement element=d.findElement(locator);
                        scrollToElementJS(locator);
                        String msg = element.getText();
                        LogsManager.info("Retrieved text from element: '"+ locator +"'Text: "+msg);
                        return !msg.isEmpty() ? msg : null;
                    }
                    catch (Exception e){
                        return null;
                    }
                }
        );    }
    public ElementActions hover (By locator){
        waitManager.fluentWait().until(d ->
        {
            try {
                WebElement element=d.findElement(locator);
                scrollToElementJS(locator);
                new Actions(d).moveToElement(element).perform();
                LogsManager.info("Hovered over element: "+locator);
                return true;
            }
            catch (Exception e){
                return false;
            }
        }
        );
        return this;
    }
    public ElementActions uploadFile(By locator , String filePath){
        String fileAbsolute=System.getProperty("user.dir") + File.separator + filePath;
        waitManager.fluentWait().until(d ->
                {
                    try {
                        WebElement element=d.findElement(locator);
                        scrollToElementJS(locator);
                        element.sendKeys(fileAbsolute);
                        LogsManager.info("Uploaded file: '"+ fileAbsolute +"'to element: "+locator);
                        return true;
                    }
                    catch (Exception e){
                        return false;
                    }
                }
        );
            return this;

    }
    //find an element
    public WebElement findElement(By locator){
        return driver.findElement(locator);
    }
    //function to scroll to an element using javascript
    public ElementActions scrollToElementJS(By locator){
        ((org.openqa.selenium.JavascriptExecutor)driver)
                .executeScript("""
                       arguments[0].scrollIntoView({behaviour:"auto" ,block:"center",inline:"center"});""",findElement(locator));
    return this;}
    //select from dropdown

    public ElementActions selectFromDropdown(By locator, String value) { // no usages
        waitManager.fluentWait().until(d -> {
            try {
                WebElement element = d.findElement(locator);
                scrollToElementJS(locator);
                Select select = new Select(element);
                select.selectByVisibleText(value);
                LogsManager.info("Selected value " + value + " from dropdown: " + locator);
                return true;
            } catch (Exception e) {
                return false;
            }
        });
        return this;
    }
}
