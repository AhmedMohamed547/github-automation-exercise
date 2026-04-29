package com.automationExcercise.tests.api;

import com.automationExcercise.apis.UserManagementAPI;
import com.automationExcercise.tests.BaseTest;
import com.automationExcercise.utils.TimeManager;
import com.automationExcercise.utils.dataReader.JsonReader;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners(com.automationExcercise.listeners.TestNGListeners.class)

public class UpdateTestAPI extends BaseTest {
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
    public void updateTest() {
        new UserManagementAPI()
                .updateUserAccount(
                        testData.getJsonData("email") + timeStamp + "@gmail.com",
                        testData.getJsonData("password"),
                        testData.getJsonData("updatedField")
                )
                .verifyUserUpdatedSuccessfully();
    }
    @Test(dependsOnMethods = {"updateTest","registerTest"})
    public void verifyCityUpdatedInUserDetails() {
        new UserManagementAPI()
                .getUserDetails(testData.getJsonData("email") + timeStamp + "@gmail.com")
                .verifyCityInDetails(testData.getJsonData("updatedField"));
    }

    @BeforeClass
    public void setUp(){
        testData=new JsonReader("payment-data");
    }


}
