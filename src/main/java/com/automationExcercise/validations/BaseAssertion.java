package com.automationExcercise.validations;

import com.automationExcercise.FileUtils;
import com.automationExcercise.utils.WaitManager;
import com.automationExcercise.utils.actions.ElementActions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public abstract class  BaseAssertion {
    protected  WebDriver driver;
    protected  WaitManager waitManager;
    protected ElementActions elementActions;
    public BaseAssertion(){

    }
    public BaseAssertion(WebDriver driver){
        this.driver=driver;
        this.elementActions=new ElementActions(driver);
        this.waitManager=new WaitManager(driver);
    }
    protected abstract void assertTrue(boolean condition,String message);
    protected abstract void assertFalse(boolean condition,String message);
    protected abstract void assertEquals(String actual,String expected,String message);

    public BaseAssertion Equals(String actual,String expected,String message)
    {
        assertEquals(actual,expected,message);
        return this;
    }
    public void isElementVisible(By locator){
        boolean flag =waitManager.fluentWait().until(driver ->
                {
                    try {
                        driver.findElement(locator).isDisplayed();
                        return true;
                    }
                    catch (Exception e){
                        return false;
                    }
                }
        );
        assertTrue(flag,"Element is not visible:" + locator);
    }
    //verify page url
    public void assertPageUrl(String expectedUrl){
        String acualUrl=driver.getCurrentUrl();
        assertEquals(acualUrl,expectedUrl,"Url does not match. Expected: "+expectedUrl+"Actual: "+acualUrl);
    }
    //verify page title
    public void assertPageTitle(String expectedTitle){
        String acualTitle=driver.getTitle();
        assertEquals(acualTitle,expectedTitle,"Title does not match. Expected: "+expectedTitle+"Actual: "+acualTitle);
    }
    //verify that file exists
    public void assertFileExists(String fileName, String message){
        waitManager.fluentWait().until(
                d -> FileUtils.isFileExists(fileName)
        );
        assertTrue(FileUtils.isFileExists(fileName),message);
    }

}

