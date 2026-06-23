package Apis;

import Utils.dataReader.PropertyReader;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import java.util.Map;

public class Builder {
    private static String baseURI= PropertyReader.getProperty("baseURL");
private Builder(){

}
public static RequestSpecification getUserManagementSpecification(Map<String,?>formParams){
    return new RequestSpecBuilder().setBaseUri(baseURI).
            setContentType(ContentType.URLENC).
            addFormParams(formParams).build();
}
}
