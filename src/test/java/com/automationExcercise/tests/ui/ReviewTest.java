package com.automationExcercise.tests.ui;

import com.automationExcercise.drivers.GUIDriver;
import com.automationExcercise.pages.component.NavigationBarComponent;
import com.automationExcercise.pages.ProductsPage;
import com.automationExcercise.tests.BaseTest;
import com.automationExcercise.utils.dataReader.JsonReader;
import org.testng.annotations.*;

@Listeners(com.automationExcercise.listeners.TestNGListeners.class)


public class ReviewTest extends BaseTest {

    @Test
    public void verifyProductDetailsTC(){
        new ProductsPage(driver)
                .navigate()
                .clickOnViewProduct(testData.getJsonData("product1.name"))
                .validateProductDetails(testData.getJsonData("product1.name"),testData.getJsonData("product1.price"));


    }
    @Test
    public void verifyReviewMsgTC(){
        new ProductsPage(driver)
                .navigate()
                .clickOnViewProduct(testData.getJsonData("product1.name")).addReview(testData.getJsonData("reviewProduct.name"),testData.getJsonData("reviewProduct.email"),testData.getJsonData("reviewProduct.reviewText"))
                .verifySuccessfulMsg(testData.getJsonData("messages.successfulMsg"));
    }






    //Configurations
    @BeforeClass
    protected void preCondition(){
        testData=new JsonReader("review-data");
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
