package com.automationExcercise.apis;

import com.automationExcercise.utils.logs.LogsManager;
import com.automationExcercise.validations.Verification;
import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.HashMap;
import java.util.Map;

public class UserManagementAPI {
    RequestSpecification requestSpecification;
    Response response;
    Verification verification;
    public UserManagementAPI(){
        //constructor
        requestSpecification= RestAssured.given();
        verification=new Verification();
    }
    //endpoints
    private static final String createAccount_endpoint = "/createAccount";
    private static final String deleteAccount_endpoint = "/deleteAccount";
    private static final String updateAccount_endpoint = "/updateAccount";
    private static final String getAccountDetails_endpoint ="/getUserDetailByEmail";
    private static final String getProductDetails_endpoint ="/searchProduct";
    //api methods
    @Step("create a new user account with full details")
    public UserManagementAPI createRegisterUserAccount(String name, String email, String pass, String title, String birth_date, String birth_month,
                                                       String birth_year,String firstName,String lastName,String company, String address1, String address2, String country, String zipcode, String state, String city, String mobile_number)
    {
        Map<String, String> formParams = new HashMap<>();
        formParams.put("name", name);
        formParams.put("email", email);
        formParams.put("password", pass);
        formParams.put("title", title);
        formParams.put("birth_date", birth_date);
        formParams.put("birth_month", birth_month);
        formParams.put("birth_year", birth_year);
        formParams.put("firstname", firstName);
        formParams.put("lastname", lastName);
        formParams.put("company", company);
        formParams.put("address1", address1);
        formParams.put("address2", address2);
        formParams.put("country", country);
        formParams.put("zipcode", zipcode);
        formParams.put("state", state);
        formParams.put("city", city);
        formParams.put("mobile_number", mobile_number);
        response = requestSpecification.spec(Builder.getUserManagementRequestSpecification(formParams))
                .post(createAccount_endpoint);
        LogsManager.info(response.asPrettyString());
        return this;
    }
    @Step("create a new user account with minimal details")
    public UserManagementAPI createRegisterUserAccount(String name, String email, String pass, String lastName,String firstName)
    {
        Map<String, String> formParams = new HashMap<>();
        formParams.put("name", name);
        formParams.put("email", email);
        formParams.put("password", pass);
        formParams.put("title", "Mr");
        formParams.put("birth_date", "1");
        formParams.put("birth_month", "January");
        formParams.put("birth_year","2000");
        formParams.put("firstname", firstName);
        formParams.put("lastname", lastName);
        formParams.put("company", "company");
        formParams.put("address1", "address1");
        formParams.put("address2", "address2");
        formParams.put("country", "India");
        formParams.put("zipcode", "123456");
        formParams.put("state", "state");
        formParams.put("city", "city");
        formParams.put("mobile_number", "1234567890");
        response = requestSpecification.spec(Builder.getUserManagementRequestSpecification(formParams))
                .post(createAccount_endpoint);
        LogsManager.info(response.asPrettyString());
        return this;
    }
    @Step("Delete user account by email")
    public UserManagementAPI deleteUserAccount(String email, String password) {
        Map<String, String> formParams = new HashMap<>();
        formParams.put("email", email);
        formParams.put("password", password);

        response = requestSpecification.spec(Builder.getUserManagementRequestSpecification(formParams))
                .delete(deleteAccount_endpoint);
        LogsManager.info(response.asPrettyString());
        return this;
    }
    @Step("Update City Field")
    public UserManagementAPI updateUserAccount(String email, String pass, String city){
        Map<String, String> formParams = new HashMap<>();
        formParams.put("email", email);
        formParams.put("password", pass);
        formParams.put("city", city);
        response = requestSpecification.spec(Builder.getUserManagementRequestSpecification(formParams))
                        .put(updateAccount_endpoint);
        LogsManager.info(response.asPrettyString());
        return this;
    }
    @Step("Get User Details by Email")
    public UserManagementAPI getUserDetails(String email){
        Map<String, String> queryParams = new HashMap<>();
        queryParams.put("email", email);
        response = requestSpecification.spec(Builder.getQueryRequestSpecification(queryParams))
                .get(getAccountDetails_endpoint);
        LogsManager.info(response.asPrettyString());
        return this;
    }
    @Step("Get Product Details")
    public UserManagementAPI getProductDetails(String search_product){
        Map<String, String> formParams = new HashMap<>();
        formParams.put("search_product", search_product);
        response = requestSpecification.spec(Builder.getUserManagementRequestSpecification(formParams))
                .post(getProductDetails_endpoint);
        LogsManager.info(response.asPrettyString());
        return this;
    }

    //validations
    @Step("Verify that user is created successfully")
    public UserManagementAPI verifyUserCreatedSuccessfully(){
        verification.Equals(response.jsonPath().get("message"),"User created!","User is not created successfully");
        return this;
    }
    @Step("Verify that user is deleted successfully")
    public UserManagementAPI verifyUserDeletedSuccessfully(){
        verification.Equals(response.jsonPath().get("message"),"Account deleted!","User is not deleted successfully");
        return this;
    }
    @Step("Verify that user is updated successfully")
    public UserManagementAPI verifyUserUpdatedSuccessfully(){
        verification.Equals(response.jsonPath().get("message"),"User updated!","User is not updated successfully");
        return this;
    }
    @Step("Verify City in Details Response: {expectedCity}")
    public UserManagementAPI verifyCityInDetails(String expectedCity) {
        String actualCity = response.jsonPath().getString("user.city");
        verification.Equals(actualCity, expectedCity, "City mismatch in database!");
        return this;
    }
    @Step("Verify Product Details Is Correct")
    public UserManagementAPI verifyProductDetailsIsCorrect(String expectedPrice,String expectedBrand) {
        String actualPrice = response.jsonPath().getString("products.price");
        String actualBrand = response.jsonPath().getString("products.brand");
        verification.Equals(actualPrice, expectedPrice, "Price doesn't match");
        verification.Equals(actualBrand, expectedBrand, "Brand doesn't match");
        return this;
    }
    @Step("Verify User Details Is Correct")
    public UserManagementAPI verifyUserDetailsIsCorrect(String expectedCity, String expectedCompany, String expectedCountry, String expectedState){
        String actualCity = response.jsonPath().getString("user.city");
        String actualCompany = response.jsonPath().getString("user.company");
        String actualCountry = response.jsonPath().getString("user.country");
        String actualState = response.jsonPath().getString("user.state");
        verification.Equals(actualCity, expectedCity, "City doesn't match");
        verification.Equals(actualCompany, expectedCompany, "Company doesn't match");
        verification.Equals(actualCountry, expectedCountry, "Country doesn't match");
        verification.Equals(actualState, expectedState, "State doesn't match");

        return this;
    }


}
