package Apis;

import Utils.dataReader.PropertyReader;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class UserManagementAPI {

RequestSpecification requestSpecification;
Response response;

    public UserManagementAPI() {
        //Given return requestSpecification
        requestSpecification= RestAssured.given();


    }
 //endpoints
    //Add endpoints in string variables

//API Methods

//Validation
}
