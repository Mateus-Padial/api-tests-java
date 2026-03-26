package com.agi.api.utils;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.response.Response;

public final class JsonUtils {

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper()
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

    private JsonUtils() {
    }

    public static <T> T fromResponse(Response response, Class<T> clazz) {
        try {
            return OBJECT_MAPPER.readValue(response.asString(), clazz);
        } catch (Exception exception) {
            throw new IllegalStateException("Failed to deserialize response to " + clazz.getSimpleName(), exception);
        }
    }
}
