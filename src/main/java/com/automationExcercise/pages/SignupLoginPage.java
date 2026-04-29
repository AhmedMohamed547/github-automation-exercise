package com.automationExcercise.pages;

import com.automationExcercise.drivers.GUIDriver;
import com.automationExcercise.pages.component.NavigationBarComponent;
import com.automationExcercise.utils.dataReader.PropertyReader;
import io.qameta.allure.Step;
import org.openqa.selenium.By;


public class SignupLoginPage {
    protected GUIDriver driver;
    private final String signupLoginEndpoint="/login";
    public NavigationBarComponent navigationBar ;
    public SignupLoginPage(GUIDriver driver) {
        this.driver=driver;
        this.navigationBar=new NavigationBarComponent(driver);
    }
    //Locators

    private final By loginEmail = By.cssSelector("[data-qa='login-email']");
    private final By loginPassword = By.cssSelector("[data-qa='login-password']");
    private final By loginButton = By.cssSelector("[data-qa='login-button']");
    private final By signupName = By.cssSelector("[data-qa='signup-name']");
    private final By signupEmail = By.cssSelector("[data-qa='signup-email']");
    private final By signupButton = By.cssSelector("[data-qa='signup-button']");
    private final By signupLabel = By.cssSelector(".signup-form > h2");
    private final By loginError = By.cssSelector("[action=\"/login\"]>p");
    private final By registerError = By.cssSelector("[action=\"/signup\"]>p");

//actions

    @Step("Navigate to Register/Login Page")
    public SignupLoginPage navigateTo() {
        driver.browser().navigateTo(PropertyReader.getProperty("baseUrlWeb") + signupLoginEndpoint);
        return this;
    }

    @Step("Enter name {email} in login field") // no usages
    public SignupLoginPage enterLoginEmail(String email) {
        driver.element().typing(loginEmail, email);
        return this;
    }
    @Step("Enter password {password} in login field") // no usages
    public SignupLoginPage enterLoginPassword(String password) {
        driver.element().typing(loginPassword, password);
        return this;
    }
    @Step("Click login button") // no usages
    public SignupLoginPage clickLoginButton() {
        driver.element().click(loginButton);
        return this;
    }
    @Step("Enter name {name} in signup field") // no usages
    public SignupLoginPage enterSignupName(String name) {
        driver.element().typing(signupName, name);
        return this;
    }
    @Step("Enter email {email} in signup field") // no usages
    public SignupLoginPage enterSignupEmail(String email) {
        driver.element().typing(signupEmail, email);
        return this;
    }
    @Step("Click signup button") // no usages
    public SignupLoginPage clickSignupButton() {
        driver.element().click(signupButton);
        return this;
    }

    //validations

    @Step("Verify new user signup visible") // no usages
    public SignupLoginPage verifyNewUserSignupVisible() {
        driver.verification().isElementVisible(signupLabel);
        return this;
    }

    @Step("Verify login error message {errorExpected}") // no usages
    public SignupLoginPage verifyLoginErrorMsg(String errorExpected) {
        String errorActual = driver.element().getText(loginError);
        driver.verification().Equals(errorActual, errorExpected, "Login error message is not as expected");
        return this;
    }

    @Step("Verify register error message {errorExpected}")
    public SignupLoginPage verifyRegisterErrorMsg(String errorExpected) {
        String errorActual = driver.element().getText(registerError);
        driver.verification().Equals(errorActual, errorExpected, "Register error message is not as expected");
        return this;
    }

}
