package com.automationExcercise.apis;

import com.automationExcercise.utils.dataReader.PropertyReader;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import java.util.Map;

public class Builder {
    private static String baseURI = PropertyReader.getProperty("baseUrlApi");
    private Builder(){

    }
    public static RequestSpecification getUserManagementRequestSpecification(Map<String,?> formParams){
        return new RequestSpecBuilder().setBaseUri(baseURI)
                .setContentType(ContentType.URLENC)
                .addFormParams(formParams)
                .build();
    }
    public static RequestSpecification getQueryRequestSpecification(Map<String,?> queryParams){
        return new RequestSpecBuilder()
                .setBaseUri(baseURI)
                .addQueryParams(queryParams)
                .build();
    }
}
