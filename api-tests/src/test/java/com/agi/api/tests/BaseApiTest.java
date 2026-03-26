package com.agi.api.tests;

import com.agi.api.client.DogApiClient;
import com.agi.api.config.ConfigurationManager;
import org.junit.jupiter.api.BeforeEach;


public abstract class BaseApiTest {

    protected DogApiClient dogApiClient;
    protected String validBreed;
    protected String invalidBreed;

    @BeforeEach
    void setUp() {
        dogApiClient = new DogApiClient();
        validBreed = ConfigurationManager.get("valid.breed");
        invalidBreed = ConfigurationManager.get("invalid.breed");
    }
}
