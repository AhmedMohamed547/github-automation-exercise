package com.automationExcercise.tests.api;

import com.automationExcercise.apis.UserManagementAPI;
import com.automationExcercise.tests.BaseTest;
import com.automationExcercise.utils.TimeManager;
import com.automationExcercise.utils.dataReader.JsonReader;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners(com.automationExcercise.listeners.TestNGListeners.class)

public class ProductDetailsTestAPI extends BaseTest {
    String timeStamp= TimeManager.getSimpleTimestamp();
    @Test
    public void verifyCorrectDetailsOfSearchedProduct () {
        new UserManagementAPI()
                .getProductDetails(testData.getJsonData("productDetails.name"))
                .verifyProductDetailsIsCorrect(testData.getJsonData("productDetails.price"), testData.getJsonData("productDetails.brand") );
    }

    @BeforeClass
    public void setUp(){
        testData=new JsonReader("products-data");
    }


}


