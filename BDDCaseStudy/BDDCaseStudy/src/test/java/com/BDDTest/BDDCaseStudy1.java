package com.BDDTest;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.json.JSONObject;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class BDDCaseStudy1 {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://reqbin.com";
    }

    @Test
    public void postRequestTest() {

        JSONObject obj = new JSONObject();
        obj.put("title", "My Name is Devansh");
        obj.put("job", "Trainee");

        
        Response response =
                given()
                    .log().all()
                    .header("Content-Type", "application/json")
                    .body(obj.toString())

                .when()
                    .post("/echo/post/json");

       
        System.out.println("Status Code " + response.getStatusCode());
        System.out.println("Response Body " + response.getBody().asString());
        System.out.println("Status Line " + response.getStatusLine());
        System.out.println("Content Type " + response.getContentType());
        System.out.println("Response Time " + response.getTime());

      
        response.then()
                .log().all()
                .statusCode(200)
                .body("success", equalTo("true"))
                .time(lessThan(5000L));
    }
}