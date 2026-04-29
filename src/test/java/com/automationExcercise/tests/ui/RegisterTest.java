package com.automationExcercise.tests.ui;

import com.automationExcercise.apis.UserManagementAPI;
import com.automationExcercise.drivers.GUIDriver;
import com.automationExcercise.pages.component.NavigationBarComponent;
import com.automationExcercise.pages.SignupLoginPage;
import com.automationExcercise.pages.SignupPage;
import com.automationExcercise.tests.BaseTest;
import com.automationExcercise.utils.TimeManager;
import com.automationExcercise.utils.dataReader.JsonReader;
import io.qameta.allure.*;
import org.testng.annotations.*;

@Listeners(com.automationExcercise.listeners.TestNGListeners.class)
@Epic("Automation Exercise")
@Feature("UI User Management")
@Story("User Registration")
@Severity(SeverityLevel.CRITICAL)
@Owner("Ahmed")

public class RegisterTest extends BaseTest {
    String timeStamp=TimeManager.getSimpleTimestamp();
    //test
    @Description("Verify user can sign up with valid data")
    @Test
    public void validSignUpTC(){
        new SignupLoginPage(driver).navigateTo()
                .enterSignupName(testData.getJsonData("name"))
                .enterSignupEmail(testData.getJsonData("email")+ timeStamp+"@gmail.com")
                .clickSignupButton();
        new SignupPage(driver)
                .fillRegistrationForm(
                        testData.getJsonData("titleMale"),
                        testData.getJsonData("password"),
                        testData.getJsonData("day"),
                        testData.getJsonData("month"),
                        testData.getJsonData("year"),
                        testData.getJsonData("firstName"),
                        testData.getJsonData("lastName"),
                        testData.getJsonData("companyName"),
                        testData.getJsonData("address1"),
                        testData.getJsonData("address2"),
                        testData.getJsonData("country"),
                        testData.getJsonData("state"),
                        testData.getJsonData("city"),
                        testData.getJsonData("zipcode"),
                        testData.getJsonData("mobileNumber")
                )
                .clickCreateAccountButton()
                .verifyAccountCreated();

        new UserManagementAPI().deleteUserAccount(
                        testData.getJsonData("email") + timeStamp + "@gmail.com",testData.getJsonData("password"))
                .verifyUserDeletedSuccessfully();


    }
    @Description("Verify user cannot sign up with account created before")
    @Test
    public void verifyErrorMessageWhenAccountCreatedBefore(){
        new UserManagementAPI().createRegisterUserAccount(
                testData.getJsonData("name"),
                testData.getJsonData("email")+timeStamp+"@gmail.com",
                testData.getJsonData("password"),
                testData.getJsonData("titleMale"),
                testData.getJsonData("day"),
                testData.getJsonData("month"),
                testData.getJsonData("year"),
                testData.getJsonData("firstName"),
                testData.getJsonData("lastName"),
                testData.getJsonData("companyName"),
                testData.getJsonData("address1"),
                testData.getJsonData("address2"),
                testData.getJsonData("country"),
                testData.getJsonData("zipcode"),
                testData.getJsonData("state"),
                testData.getJsonData("city"),
                testData.getJsonData("mobileNumber")
        )
                .verifyUserCreatedSuccessfully();
        new SignupLoginPage(driver).navigateTo()
                .enterSignupName(testData.getJsonData("name"))
                .enterSignupEmail(testData.getJsonData("email")+timeStamp+"@gmail.com")
                .clickSignupButton()
                .verifyRegisterErrorMsg(testData.getJsonData("messages.error"));

        new UserManagementAPI().deleteUserAccount(
                        testData.getJsonData("email") + timeStamp + "@gmail.com",testData.getJsonData("password"))
                .verifyUserDeletedSuccessfully();

    }
    @Description("Verify user cannot sign up with account created before")
    @Test
    public void invalidRegisterTC(){}
    //Configurations
    @BeforeClass
    protected void preCondition(){
        testData=new JsonReader("register-data");
    }
    @BeforeMethod
    public void setUp(){
        driver=new GUIDriver();
        new NavigationBarComponent(driver).navigate();
       // driver.browser().closeExtensionTab();
    }
    @AfterMethod
    public void tearDown(){
     driver.quitDriver();
    }
}
