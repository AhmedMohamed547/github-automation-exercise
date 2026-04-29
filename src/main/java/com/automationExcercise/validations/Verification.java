package com.automationExcercise.validations;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

//Hard Assertion : ba3ml verify fe 7alet ani ha verify be 7aga wa7da bs
public class Verification extends BaseAssertion {

    public Verification(WebDriver driver) {
        super(driver);
    }
    public Verification() {
        super();
    }
    @Override
    protected void assertTrue(boolean condition, String message) {
        Assert.assertTrue(condition,message);
    }

    @Override
    protected void assertFalse(boolean condition, String message) {
        Assert.assertFalse(condition,message);
    }

    @Override
    protected void assertEquals(String actual, String expected, String message) {
        Assert.assertEquals(actual,expected,message);
    }
}
