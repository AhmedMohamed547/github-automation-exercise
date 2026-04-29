package com.automationExcercise.pages;

import com.automationExcercise.drivers.GUIDriver;
import com.automationExcercise.pages.component.NavigationBarComponent;
import com.automationExcercise.utils.dataReader.PropertyReader;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class ProductDetailsPage {
    public NavigationBarComponent navigationBar;
    protected GUIDriver driver;
    public ProductDetailsPage(GUIDriver driver) {
        this.driver = driver;
        this.navigationBar = new NavigationBarComponent(driver);
    }
    //variables
    public String productDetailsEndpoint = "/product_details/2";

    //Locators
    private final By productName=By.cssSelector(".product-information>h2");
    private final By productPrice=By.cssSelector(".product-information>span>span");
    private final By name=By.id("name");
    private final By email=By.id("email");
    private final By review=By.id("review");
    private final By submitButton = By.id("button-review");
    private final By successfulMsg = By.xpath("//div[@class=\"alert-success alert\"]/span");

    // actions
    @Step("Navigate to Product details page")
    public ProductDetailsPage navigate(){
        driver.browser().navigateTo(PropertyReader.getProperty("baseUrlWeb")+productDetailsEndpoint);
        return this;
    }
    @Step("Write your Review")
    public ProductDetailsPage addReview(String name , String emailAddress , String textArea){
        driver.element().typing(this.name,name);
        driver.element().typing(email,emailAddress);
        driver.element().typing(review,textArea).click(submitButton);
        return this;
    }

    //validations
    @Step("Validate successful message")
    public ProductDetailsPage validateProductDetails(String expectedProductName,String expectedProductPrice){
        String actualProductName = driver.element().getText(productName);
        String actualProductPrice = driver.element().getText(productPrice);
        driver.validation().Equals(actualProductName,expectedProductName,"Wrong name");
        driver.validation().Equals(actualProductPrice,expectedProductPrice,"Wrong price");

        return this;
    }
    @Step("Validate successful message")
    public ProductDetailsPage verifySuccessfulMsg(String expectedMsg){
        String actualMsg = driver.element().getText(successfulMsg);
        driver.verification().Equals(actualMsg,expectedMsg,"Unsuccessful review");
        return this;
    }
}
