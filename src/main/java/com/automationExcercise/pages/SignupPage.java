package com.automationExcercise.pages;

import com.automationExcercise.drivers.GUIDriver;
import com.automationExcercise.pages.component.NavigationBarComponent;
import io.qameta.allure.Step;
import org.openqa.selenium.By;


public class SignupPage {
    private final GUIDriver driver;
    public SignupPage(GUIDriver driver) {
        this.driver=driver;
    }

    //locators

    private final By password = By.id("password");
    private final By day = By.id("days");
    private final By month = By.id("months");
    private final By year = By.id("years");
    private final By newsletter = By.id("newsletter");
    private final By specialOffers = By.id("optin");
    private final By firstName = By.id("first_name");
    private final By lastName = By.id("last_name");
    private final By company = By.id("company");
    private final By address1 = By.id("address1");
    private final By address2 = By.id("address2");
    private final By country = By.id("country");
    private final By state = By.id("state");
    private final By city = By.id("city");
    private final By zipcode = By.id("zipcode");
    private final By mobileNumber = By.id("mobile_number");
    private final By createAccountButton = By.cssSelector("[data-qa=\"create-account\"]");
    private final By accountCreatedLabel = By.tagName("p");
    private final By continueButton = By.cssSelector("[data-qa=\"continue-button\"]");

    //actions
    @Step("Choose Title")
    private SignupPage chooseTitle(String title){
        // implementation for choosing title
        By titleLocator = By.xpath("//input [@value='Mr']");
        driver.element().click(titleLocator);
        return this;
    }
    @Step("Fill Registration Form") // no usages
    public SignupPage fillRegistrationForm(String title,
                                           String passwordText,
                                           String dayText,
                                           String monthText,
                                           String yearText,
                                           String firstNameText,
                                           String lastNameText,
                                           String companyText,
                                           String address1Text,
                                           String address2Text,
                                           String countryText,
                                           String stateText,
                                           String cityText,
                                           String zipcodeText,
                                           String mobileNumberText) {
        chooseTitle(title);
        driver.element().typing(password, passwordText);
        driver.element().selectFromDropdown(day, dayText);
        driver.element().selectFromDropdown(month, monthText);
        driver.element().selectFromDropdown(year, yearText);
        driver.element().click(newsletter);
        driver.element().click(specialOffers);
        driver.element().typing(firstName, firstNameText);
        driver.element().typing(lastName, lastNameText);
        driver.element().typing(company, companyText);
        driver.element().typing(address1, address1Text);
        driver.element().typing(address2, address2Text);
        driver.element().selectFromDropdown(country, countryText);
        driver.element().typing(state, stateText);
        driver.element().typing(city, cityText);
        driver.element().typing(zipcode, zipcodeText);
        driver.element().typing(mobileNumber, mobileNumberText);

        return this;
    }
    @Step ("Click create account button")
    public SignupPage clickCreateAccountButton(){
        driver.element().click(createAccountButton);
        return this;
    }
    @Step ("Click continue button")
    public NavigationBarComponent clickContinueButton(){
        driver.element().click(continueButton);
        return new NavigationBarComponent(driver);
    }
    //validations
    @Step ("Verify Account Created")
    public SignupPage verifyAccountCreated(){
        driver.verification().isElementVisible(accountCreatedLabel);
        return this;
    }

}

