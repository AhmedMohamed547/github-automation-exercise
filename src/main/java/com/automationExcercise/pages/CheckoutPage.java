package com.automationExcercise.pages;

import com.automationExcercise.drivers.GUIDriver;
import com.automationExcercise.pages.component.NavigationBarComponent;
import com.automationExcercise.utils.dataReader.PropertyReader;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class CheckoutPage {
    protected GUIDriver driver;
    private final String checkoutEndpoint = "/checkout";
    public NavigationBarComponent navigationBar;

    public CheckoutPage(GUIDriver driver) {
        this.driver = driver;
        this.navigationBar = new NavigationBarComponent(driver);
    }

    //locators
    private final By placeOrderButton = By.xpath("//a[.='Place Order']");
    //delivery address
    private final By deliveryName = By.xpath("//ul[@id='address_delivery']/li[@class='address_firstname address_lastname']");
    private final By deliveryCompany = By.xpath("//ul[@id='address_delivery']/li[@class='address_address1 address_address2'][1]");
    private final By deliveryAddress1 = By.xpath("//ul[@id='address_delivery']/li[@class='address_address1 address_address2'][2]");
    private final By deliveryAddress2 = By.xpath("//ul[@id='address_delivery']/li[@class='address_address1 address_address2'][3]");
    private final By deliveryCityStateZipcode = By.xpath("//ul[@id='address_delivery']/li[@class='address_city address_state_name address_postcode']");
    private final By deliveryCountry = By.xpath("//ul[@id='address_delivery']/li[@class='address_country_name']");
    private final By deliveryPhone = By.xpath("//ul[@id='address_delivery']/li[@class='address_phone']");

    //billing address
    private final By billingName = By.xpath("//ul[@id='address_invoice']/li[@class='address_firstname address_lastname']");
    private final By billingCompany = By.xpath("//ul[@id='address_invoice']/li[@class='address_address1 address_address2'][1]");
    private final By billingAddress1 = By.xpath("//ul[@id='address_invoice']/li[@class='address_address1 address_address2'][2]");
    private final By billingAddress2 = By.xpath("//ul[@id='address_invoice']/li[@class='address_address1 address_address2'][3]");
    private final By billingCityStateZipcode = By.xpath("//ul[@id='address_invoice']/li[@class='address_city address_state_name address_postcode']");
    private final By billingCountry = By.xpath("//ul[@id='address_invoice']/li[@class='address_country_name']");
    private final By billingPhone = By.xpath("//ul[@id='address_invoice']/li[@class='address_phone']");

    //actions
    @Step("Navigate To Checkout Page")
    public CheckoutPage navigate(){
        driver.browser().navigateTo(PropertyReader.getProperty("baseUrlWeb")+checkoutEndpoint);
        return this;
    }
    @Step("Click on Place Order Button")
    public PaymentPage clickOnPlaceOrder(){
        driver.element().click(placeOrderButton);
        return new PaymentPage(driver);
    }

    //verification
    @Step("Verify Delivery Address")
    public CheckoutPage verifyDeliveryAddress(String title, String fName, String lName, String company,String address1, String address2,
                                              String city,String state,String country,String zipCode, String phone ){

        driver.verification().Equals(driver.element().getText(deliveryName),(title+". "+fName+" "+lName),"The value doesn't match")
        .Equals(driver.element().getText(deliveryCompany),company,"The value doesn't match")
        .Equals(driver.element().getText(deliveryAddress1),address1,"The value doesn't match")
        .Equals(driver.element().getText(deliveryAddress2),address2,"The value doesn't match")
        .Equals(driver.element().getText(deliveryCityStateZipcode),(city+" "+state+" "+zipCode),"The value doesn't match")
        .Equals(driver.element().getText(deliveryCountry),country,"The value doesn't match")
        .Equals(driver.element().getText(deliveryPhone),phone,"The value doesn't match");
    return this;
    }
    @Step("Verify Billing Address")
    public CheckoutPage verifyBillingAddress(String title, String fName, String lName, String company,String address1, String address2,
                                              String city,String state,String country,String zipCode, String phone ){

        driver.verification().Equals(driver.element().getText(billingName),(title+". "+fName+" "+lName),"The value doesn't match")
                .Equals(driver.element().getText(billingCompany),company,"The value doesn't match")
                .Equals(driver.element().getText(billingAddress1),address1,"The value doesn't match")
                .Equals(driver.element().getText(billingAddress2),address2,"The value doesn't match")
                .Equals(driver.element().getText(billingCityStateZipcode),(city+" "+state+" "+zipCode),"The value doesn't match")
                .Equals(driver.element().getText(billingCountry),country,"The value doesn't match")
                .Equals(driver.element().getText(billingPhone),phone,"The value doesn't match");
        return this;
    }
}