package com.automationExcercise.tests.ui;

import com.automationExcercise.drivers.GUIDriver;
import com.automationExcercise.drivers.UITest;
import com.automationExcercise.pages.component.NavigationBarComponent;
import com.automationExcercise.pages.ProductsPage;
import com.automationExcercise.tests.BaseTest;
import com.automationExcercise.utils.dataReader.JsonReader;
import io.qameta.allure.*;
import org.testng.annotations.*;

@Listeners(com.automationExcercise.listeners.TestNGListeners.class)


@Epic("Products Management")
@Feature("UI Products Details")
@Story("Products Details")
@Severity(SeverityLevel.CRITICAL)
@Owner("Ahmed")
@UITest

public class ProductsTest extends BaseTest {

    @Test
    @Description("Search for a product and validate its details")
    public void searchForProduct() {
        new ProductsPage(driver)
                .navigate()
                .searchProduct(testData.getJsonData( "searchedProduct.name"))
        .validateProductDetails(
                testData.getJsonData("searchedProduct.name"),
        testData.getJsonData("searchedProduct.price")
        );
    }

    @Test
    @Description("Add a product to the cart without logging in")
    public void addProductToCartWithoutLogin() {
        new ProductsPage(driver)
                .navigate()
                .clickOnAddToCart(testData.getJsonData("product1.name"))
        .validateItemAddedLabel(
                testData.getJsonData("messages.cartAdded")
        );
    }


    //Configurations
    @BeforeClass
    protected void preCondition(){
        testData=new JsonReader("products-data");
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
