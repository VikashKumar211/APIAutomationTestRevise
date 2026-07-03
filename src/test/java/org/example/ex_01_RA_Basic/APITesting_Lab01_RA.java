package org.example.ex_01_RA_Basic;

import io.restassured.RestAssured;

public class APITesting_Lab01_RA {
    public static void main(String[] args) {
        RestAssured.given()
                .baseUri("https://restful-booker.herokuapp.com/ping")
                .when()
                .get()

                .then()
                .log().all().statusCode(200);
        //expected o/p is 201 status code
    }
}
