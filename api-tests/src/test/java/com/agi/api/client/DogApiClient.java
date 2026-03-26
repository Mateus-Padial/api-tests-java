package com.agi.api.client;

import io.restassured.response.Response;
import io.qameta.allure.restassured.AllureRestAssured;

public class DogApiClient extends BaseApiClient {

    public Response listAllBreeds() {
        return request()
                .filter(new AllureRestAssured())
                .when()
                .get("/breeds/list/all")
                .then()
                .extract()
                .response();
    }

    public Response getImagesByBreed(String breed) {
        return request()
                .filter(new AllureRestAssured())
                .pathParam("breed", breed)
                .when()
                .get("/breed/{breed}/images")
                .then()
                .extract()
                .response();
    }

    public Response getRandomImage() {
        return request()
                .filter(new AllureRestAssured())
                .when()
                .get("/breeds/image/random")
                .then()
                .extract()
                .response();
    }
}
