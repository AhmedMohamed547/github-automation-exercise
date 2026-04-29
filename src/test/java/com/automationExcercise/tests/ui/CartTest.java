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
@Epic("Cart Management")
@Feature("UI Cart Details")
@Story("Cart Details")
@Severity(SeverityLevel.CRITICAL)
@Owner("Ahmed")
@UITest
public class CartTest extends BaseTest {

    @Test
    public void verifyProductDetailsOnCart(){
        new ProductsPage(driver)
                .navigate()
                .clickOnAddToCart(testData.getJsonData("product.name"))
                .validateItemAddedLabel(testData.getJsonData("messages.cartAdded"))
                .clickOnViewCart()
                .verifyProductDetailsOnCart(
                        testData.getJsonData("product.name"),
                        testData.getJsonData("product.price"),
                        testData.getJsonData("product.quantity"),
                        testData.getJsonData("product.total")
                );
    }
    @BeforeClass
    protected void preCondition(){
        testData=new JsonReader("cart-data");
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
