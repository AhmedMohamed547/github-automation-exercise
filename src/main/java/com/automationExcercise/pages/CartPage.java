package com.automationExcercise.pages;

import com.automationExcercise.drivers.GUIDriver;
import com.automationExcercise.pages.component.NavigationBarComponent;
import com.automationExcercise.utils.dataReader.PropertyReader;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class CartPage {
    protected GUIDriver driver;
    private final String cartEndpoint="/view_cart";
    public NavigationBarComponent navigationBar ;
    public CartPage(GUIDriver driver) {
        this.driver=driver;
        this.navigationBar=new NavigationBarComponent(driver);
    }
    // locators
    private final By proceedToCheckoutButton = By.xpath("//a[text()='Proceed To Checkout']");

    // dynamic locators
    private By productsName(String productName) {
        return By.xpath("(//h4/a[text()='" + productName + "'])[1]");
    }
    private By productPrice(String productName) {
        return By.xpath("(//h4/a[text()='" + productName + "']//following::td[@class='cart_price']/p)[1]");
    }
    private By productQuantity(String productName) {
        return By.xpath("(//h4/a[text()='" + productName + "']//following::td[@class='cart_quantity']/button)[1]");
    }
    private By productTotal(String productName) {
        return By.xpath("(//h4/a[text()='" + productName + "']//following::td[@class='cart_total']/p)[1]");
    }
    private By removeProductDL(String productName) {
        return By.xpath("(//h4/a[text()='" + productName + "']//following::td[@class='cart_delete']/a)[1]");
    }

    //Actions
    @Step("Navigate to Cart Page")
    public CartPage navigate() {
        driver.browser().navigateTo(PropertyReader.getProperty("baseUrlWeb") + cartEndpoint);
        return this;
    }
    @Step("Click On Proceed To Checkout Button")
    public CheckoutPage clickOnProceedToCheckout() {
        driver.element().click(proceedToCheckoutButton);
        return new CheckoutPage(driver);
    }
    @Step("Remove Product From Cart")
    public CartPage removeProduct(String pName) {
        driver.element().click(removeProductDL(pName));
        return this;
    }

    //validations
    @Step("Verify Product Details On Cart")
    public CartPage verifyProductDetailsOnCart(String productName, String productPrice, String productQuantity, String productTotal) {
        driver.verification().isElementVisible(productsName(productName));
        String actualProductName = driver.element().getText(productsName(productName));
        String actualProductPrice = driver.element().getText(productPrice(productName));
        String actualProductQuantity = driver.element().getText(productQuantity(productName));
        String actualProductTotal = driver.element().getText(productTotal(productName));

        driver.validation().Equals(actualProductName, productName, "Product Name is not matched")
                .Equals(actualProductPrice, productPrice, "Product Price is not matched")
                .Equals(actualProductQuantity, productQuantity, "Product Quantity is not matched")
                .Equals(actualProductTotal, productTotal, "Product Total is not matched");
        return this;
    }

}
