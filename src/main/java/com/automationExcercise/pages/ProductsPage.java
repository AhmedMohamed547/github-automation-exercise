package com.automationExcercise.pages;

import com.automationExcercise.drivers.GUIDriver;
import com.automationExcercise.pages.component.NavigationBarComponent;
import com.automationExcercise.utils.dataReader.PropertyReader;
import com.automationExcercise.utils.logs.LogsManager;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class ProductsPage {
        public NavigationBarComponent navigationBar;
        protected GUIDriver driver;

        // Constructor
    public ProductsPage(GUIDriver driver) {
            this.driver = driver;
            this.navigationBar = new NavigationBarComponent(driver);
        }
        //variables
        public String productPage = "/products";

        // Locators
        private final By searchField = By.id("search_product");
        private final By searchButton = By.id("submit_search");
        private final By itemAddedLabel = By.cssSelector(".modal-body > p");
        private final By viewCartButton = By.cssSelector("p > [href=\"/view_cart\"]");
        private final By continueShoppingButton = By.cssSelector(".modal-footer > button");

        // Dynamic locators
        private By productName(String productName) {
            return By.xpath("//div[@class='productinfo text-center']/p[.='" + productName + "']");
        }
        private By productPrice(String productName) {
            return By.xpath("//div[@class='productinfo text-center']/p[.='" + productName + "']//preceding-sibling::h2");
        }
        private By hoverOnProduct(String productName) {
            return By.xpath("(//div[@class='productinfo text-center']/p[.='" + productName + "'])[1]");
        }
        private By addToCartButton(String productName) {
            return By.xpath("//div[@class='product-overlay']//p[.='" + productName + "']//following-sibling::a");
        }
        private By viewProduct(String productName) {
            return By.xpath("//p[.='" + productName + "']//following::div[@class='choose'][1]");
        }
        private By xpath(String productName) {
            return By.xpath("//p[.='" + productName + "']");
        }
        // actions
    @Step("Navigate to product page")
    public ProductsPage navigate (){
            driver.browser().navigateTo(PropertyReader.getProperty("baseUrlWeb") + productPage);
            return this;
    }
    @Step("Search for product: {productName}")
    public ProductsPage searchProduct (String productName){
            driver.element().typing(searchField,productName)
                    .click(searchButton);
            return this;
    }
    @Step("Click on Add to Cart for product: {productName}")
    public ProductsPage clickOnAddToCart(String productName) {
            driver.element().hover(hoverOnProduct(productName));
        driver.verification().isElementVisible(addToCartButton(productName));
        driver.element().click(addToCartButton(productName));
        return this;
    }
    @Step("Click on View Product for product: {productName}")
    public ProductDetailsPage clickOnViewProduct(String productName) {
        driver.element().click(viewProduct(productName));
        return new ProductDetailsPage(driver);
    }
    @Step("Click on View Cart")
    public CartPage clickOnViewCart() {
        driver.element().click(viewCartButton);
        return new CartPage(driver);
    }
    @Step("Click on Continue Shopping")
    public ProductsPage clickOnContinueShopping() {
        driver.element().click(continueShoppingButton);
        return this;
    }
    //validations
    @Step("Validate product details for {productName} with price{productPrice}")
    public ProductsPage validateProductDetails(String productName, String productPrice) {
        String actualProductName = driver.element().getText(productName(productName));
        String actualProductPrice = driver.element().getText(this.productPrice(productName));
        LogsManager.info("Validating product details for:" + actualProductName, "with price:" + actualProductPrice);
        driver.validation().Equals(actualProductName, productName,  "Product name does not match");
        return this;
    }
    @Step("Validate item added label contains:{expectedText}")
    public ProductsPage validateItemAddedLabel(String expectedText) {
        String actualText = driver.element().getText(itemAddedLabel);
        LogsManager.info("Validating item added label:" + actualText);
        driver.verification().Equals(actualText, expectedText,  "Item added Label does not match expected text");
        return this;
    }


}
