package com.automationExcercise.validations;

import com.automationExcercise.utils.logs.LogsManager;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.asserts.SoftAssert;

//Soft Assertion : ba3ml validate fe 7alet ani ha validate be 7agten
public class Validation extends BaseAssertion {
    public static SoftAssert softAssert=new SoftAssert();
    private static boolean used =false;//flage to track
    public Validation(WebDriver driver) {
        super(driver);
    }
    public Validation() {
        super();
    }

    @Override
    protected void assertTrue(boolean condition, String message) {
        used=true;//Mark that an assertion was made
        softAssert.assertTrue(condition,message);
    }

    @Override
    protected void assertFalse(boolean condition, String message) {
        used=true;//Mark that an assertion was made
        softAssert.assertFalse(condition,message);
    }

    @Override
    protected void assertEquals(String actual, String expected, String message) {
        used=true;//Mark that an assertion was made
        softAssert.assertEquals(actual,expected,message);
    }
    public static void assertAll(ITestResult result){
        if (!used) return; // If no assertion was made, do nothing
        try {
            softAssert.assertAll();
        }
        catch (Exception e){
            LogsManager.error("Assertion failed:",e.getMessage());
            result.setStatus(ITestResult.FAILURE);
            result.setThrowable(e);
        }
        finally {
            softAssert=new SoftAssert();//Reset the soft asser instance

        }
    }
}
