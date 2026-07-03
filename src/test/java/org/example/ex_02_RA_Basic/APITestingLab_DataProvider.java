package org.example.ex_02_RA_Basic;

import io.restassured.RestAssured;

public class APITestingLab_DataProvider {

    public static void verifyPincode(String pincode, int expectedStatusCode){

        RestAssured
                .given()
                .baseUri("https://api.zippopotam.us")
                .basePath("/IN/" + pincode)
                .when()
                .get()
                .then()
                .log().all()
                .statusCode(expectedStatusCode);
    }

    public static void main(String[] args) {

        verifyPincode("110048",200);

        verifyPincode("@34",404);

        verifyPincode("",404);
    }

}
