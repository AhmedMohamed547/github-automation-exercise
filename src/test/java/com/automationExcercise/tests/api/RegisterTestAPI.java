package com.automationExcercise.tests.api;

import com.automationExcercise.apis.UserManagementAPI;
import com.automationExcercise.drivers.GUIDriver;
import com.automationExcercise.pages.component.NavigationBarComponent;
import com.automationExcercise.tests.BaseTest;
import com.automationExcercise.utils.TimeManager;
import com.automationExcercise.utils.dataReader.JsonReader;
import io.qameta.allure.*;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(com.automationExcercise.listeners.TestNGListeners.class)
@Epic("Automation Exercise")
@Feature("UI User Management")
@Story("User Registration")
@Severity(SeverityLevel.CRITICAL)
@Owner("Ahmed")

public class RegisterTestAPI extends BaseTest {
    String timeStamp= TimeManager.getSimpleTimestamp();

    @Test
    public void registerTest() {
        new UserManagementAPI().createRegisterUserAccount(
                        testData.getJsonData("name"),
                        testData.getJsonData("email") + timeStamp + "@gmail.com",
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

    }
    @Test(dependsOnMethods = {"registerTest"})
    public void CheckUserInfo(){
        new UserManagementAPI().getUserDetails(testData.getJsonData("email") + timeStamp + "@gmail.com")
                .verifyUserDetailsIsCorrect(
                        testData.getJsonData("city"),
                        testData.getJsonData("companyName"),
                        testData.getJsonData("country"),
                        testData.getJsonData("state")
                );
    }
    @BeforeClass
    public void setUp(){
        testData=new JsonReader("payment-data");
    }
}
