package com.agi.api.client;

import com.agi.api.config.ConfigurationManager;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public abstract class BaseApiClient {

    private static final RequestSpecification REQUEST_SPECIFICATION = new RequestSpecBuilder()
            .setBaseUri(ConfigurationManager.get("base.url"))
            .setContentType(ContentType.JSON)
            .log(LogDetail.URI)
            .build();

    protected RequestSpecification request() {
        return RestAssured.given()
                .spec(REQUEST_SPECIFICATION)
                .log().ifValidationFails();
    }
}
