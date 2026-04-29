package com.automationExcercise.pages;

import com.automationExcercise.drivers.GUIDriver;
import com.automationExcercise.pages.component.NavigationBarComponent;
import com.automationExcercise.utils.dataReader.PropertyReader;
import io.qameta.allure.Description;
import org.openqa.selenium.By;

public class PaymentPage {
    protected GUIDriver driver;
    private final String checkoutEndpoint = "/checkout";
    public NavigationBarComponent navigationBar;
    private final String paymentEndpoint = "/payment";

    public PaymentPage(GUIDriver driver) {
        this.driver = driver;
        this.navigationBar = new NavigationBarComponent(driver);
    }
    //locators
    private final By nameOnCard = By.name("name_on_card");
    private final By cardNumber = By.name("card_number");
    private final By cvc = By.className("card-cvc");
    private final By expiryMonth = By.className("card-expiry-month");
    private final By expiryYear = By.className("card-expiry-year");
    private final By payAndConfirmButton = By.id("submit");
    private final By successfulLabel = By.xpath("//div[@class='col-sm-9 col-sm-offset-1']/p");
    private final By downloadInvoiceButton = By.xpath("//div[@class='col-sm-9 col-sm-offset-1']/a");
    private final By continueButton = By.xpath("//div[@class='pull-right']/a");
    //actions
    @Description("Navigate To Payment Page")
    public PaymentPage navigate(){
        driver.browser().navigateTo(PropertyReader.getProperty("baseUrlWeb")+paymentEndpoint);
        return this;
    }
    @Description("Fill Payment Info")
    public PaymentPage fillPaymentInfo(String nameOnCard, String cardNumber, String cvc,
                                       String expiryMonth, String expiryYear){
        driver.element().typing(this.nameOnCard,nameOnCard).typing(this.cardNumber,cardNumber).typing(this.cvc,cvc)
                .typing(this.expiryMonth,expiryMonth).typing(this.expiryYear,expiryYear);
        return this;
    }
    @Description("Click On Pay And Confirm Order Button")
    public PaymentPage clickOnPayAndConfirmOrder(){
        driver.element().click(payAndConfirmButton);
        return this;
    }
    @Description("Click On Download Invoice")
    public PaymentPage clickOnDownloadInvoice(){
        driver.element().click(downloadInvoiceButton);
        return this;
    }
    @Description("Click On Continue Button")
    public HomePage clickOnContinueButton(){
        driver.element().click(continueButton);
        return new HomePage();
    }
    //verifications
    @Description("Verify That Order Placed Successfully")
    public PaymentPage verifyOrderPlaced(String expectedMsg){
        driver.verification().isElementVisible(successfulLabel);
        driver.verification().Equals(driver.element().getText(successfulLabel),expectedMsg,"The message doesn't match");
        return this;
    }
    public PaymentPage verifyDownloadedFile(String invoiceName){
        driver.verification().assertFileExists(invoiceName,"File is not existed");
        return this;
    }

}
