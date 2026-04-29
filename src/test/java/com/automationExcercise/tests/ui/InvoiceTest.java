package com.automationExcercise.tests.ui;

import com.automationExcercise.apis.UserManagementAPI;
import com.automationExcercise.drivers.GUIDriver;
import com.automationExcercise.pages.CartPage;
import com.automationExcercise.pages.PaymentPage;
import com.automationExcercise.pages.ProductsPage;
import com.automationExcercise.pages.SignupLoginPage;
import com.automationExcercise.pages.component.NavigationBarComponent;
import com.automationExcercise.tests.BaseTest;
import com.automationExcercise.utils.TimeManager;
import com.automationExcercise.utils.dataReader.JsonReader;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners(com.automationExcercise.listeners.TestNGListeners.class)

public class InvoiceTest extends BaseTest {
    String timeStamp= TimeManager.getSimpleTimestamp();

    @Test
    public void registerNewAccount(){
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
    }
    @Test(dependsOnMethods = "registerNewAccount")
    public void loginToAccount(){
        new SignupLoginPage(driver).navigateTo()
                .enterLoginEmail(testData.getJsonData("email") + timeStamp + "@gmail.com")
                .enterLoginPassword(testData.getJsonData("password"))
                .clickLoginButton()
                .navigationBar
                .verifyUserLabel(testData.getJsonData("name"));
    }
    @Test(dependsOnMethods = {"loginToAccount","registerNewAccount"})
    public void addProductToCart(){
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
    @Test(dependsOnMethods = {"addProductToCart","loginToAccount","registerNewAccount"})
    public void checkout(){
        new CartPage(driver)
                .clickOnProceedToCheckout()
                .verifyDeliveryAddress(
                        testData.getJsonData("titleMale"),
                        testData.getJsonData("firstName"),
                        testData.getJsonData("lastName"),
                        testData.getJsonData("companyName"),
                        testData.getJsonData("address1"),
                        testData.getJsonData("address2"),
                        testData.getJsonData("city"),
                        testData.getJsonData("state"),
                        testData.getJsonData("country"),
                        testData.getJsonData("zipcode"),
                        testData.getJsonData("mobileNumber")
                )
                .verifyBillingAddress(testData.getJsonData("titleMale"),
                        testData.getJsonData("firstName"),
                        testData.getJsonData("lastName"),
                        testData.getJsonData("companyName"),
                        testData.getJsonData("address1"),
                        testData.getJsonData("address2"),
                        testData.getJsonData("city"),
                        testData.getJsonData("state"),
                        testData.getJsonData("country"),
                        testData.getJsonData("zipcode"),
                        testData.getJsonData("mobileNumber")
                )
                .clickOnPlaceOrder();
    }
    @Test(dependsOnMethods = {"checkout","addProductToCart","loginToAccount","registerNewAccount"})
    public void placeOrder() {
        new PaymentPage(driver)
                .fillPaymentInfo(
                        testData.getJsonData("paymentInfo.nameOnCard"),
                        testData.getJsonData("paymentInfo.cardNumber"),
                        testData.getJsonData("paymentInfo.cvc"),
                        testData.getJsonData("paymentInfo.expiryMonth"),
                        testData.getJsonData("paymentInfo.expiryYear")
                ).clickOnPayAndConfirmOrder()
                .verifyOrderPlaced(testData.getJsonData("messages.orderPlaced"));
    }
    @Test(dependsOnMethods = {"placeOrder","checkout","addProductToCart","loginToAccount","registerNewAccount"})
    public void downloadInvoice(){
        new PaymentPage(driver)
                .clickOnDownloadInvoice()
                .verifyDownloadedFile(testData.getJsonData("invoiceName"))
                .clickOnContinueButton();
    }
    @Test(dependsOnMethods = {"downloadInvoice","placeOrder","checkout","addProductToCart","loginToAccount","registerNewAccount"})
    public void deleteAccount(){
        new UserManagementAPI().deleteUserAccount(
                        testData.getJsonData("email") + timeStamp + "@gmail.com",testData.getJsonData("password"))
                .verifyUserDeletedSuccessfully();
    }




    @BeforeClass
    public void setUp(){
        testData=new JsonReader("payment-data");
        driver=new GUIDriver();
        new NavigationBarComponent(driver).navigate();
        // driver.browser().closeExtensionTab();
    }
    @AfterClass
    public void tearDown(){
        driver.quitDriver();
    }
}
