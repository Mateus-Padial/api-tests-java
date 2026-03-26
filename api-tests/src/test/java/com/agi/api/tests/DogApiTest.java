package com.agi.api.tests;

import static org.assertj.core.api.Assertions.assertThat;

import com.agi.api.model.BreedImagesResponse;
import com.agi.api.model.BreedListResponse;
import com.agi.api.model.RandomImageResponse;
import com.agi.api.utils.JsonUtils;
import com.agi.api.utils.SchemaValidator;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.restassured.response.Response;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@Feature("Dog CEO API")
class DogApiTest extends BaseApiTest {

    @Test
    @DisplayName("Should list all dog breeds with success status")
    @Description("Validates status code, JSON schema and key business data for the list all breeds endpoint.")
    void shouldListAllBreedsSuccessfully() {
        Response response = dogApiClient.listAllBreeds();

        response.then().statusCode(200);
        SchemaValidator.validate(response, "schemas/list-all-breeds-schema.json");

        BreedListResponse breedListResponse = JsonUtils.fromResponse(response, BreedListResponse.class);
        Map<String, List<String>> breeds = breedListResponse.getMessage();

        assertThat(breedListResponse.getStatus()).isEqualTo("success");
        assertThat(breeds)
                .isNotNull()
                .isNotEmpty()
                .containsKeys("hound", "pug", "retriever");
        assertThat(breeds.get("retriever")).contains("chesapeake", "golden", "flatcoated");
    }

    @Test
    @DisplayName("Should return images for a valid breed")
    @Description("Validates that a known breed returns a non-empty list of image URLs and matches the expected schema.")
    void shouldReturnImagesForAValidBreed() {
        Response response = dogApiClient.getImagesByBreed(validBreed);

        response.then().statusCode(200);
        SchemaValidator.validate(response, "schemas/breed-images-schema.json");

        BreedImagesResponse breedImagesResponse = JsonUtils.fromResponse(response, BreedImagesResponse.class);

        assertThat(breedImagesResponse.getStatus()).isEqualTo("success");
        assertThat(breedImagesResponse.getMessage())
                .isNotNull()
                .isNotEmpty()
                .allMatch(url -> url.contains("/" + validBreed + "-") || url.contains("/" + validBreed + "/"));
    }

    @Test
    @DisplayName("Should return 404 for an invalid breed")
    @Description("Validates negative behavior when an invalid breed is requested.")
    void shouldReturnNotFoundForAnInvalidBreed() {
        Response response = dogApiClient.getImagesByBreed(invalidBreed);

        response.then().statusCode(404);

        assertThat(response.jsonPath().getString("status")).isEqualTo("error");
        assertThat(response.jsonPath().getString("message"))
                .isNotBlank()
                .containsIgnoringCase("breed not found");
    }

    @Test
    @DisplayName("Should return a random image")
    @Description("Validates status code, schema and image URL format for the random image endpoint.")
    void shouldReturnRandomImageSuccessfully() {
        Response response = dogApiClient.getRandomImage();

        response.then().statusCode(200);
        SchemaValidator.validate(response, "schemas/random-image-schema.json");

        RandomImageResponse randomImageResponse = JsonUtils.fromResponse(response, RandomImageResponse.class);

        assertThat(randomImageResponse.getStatus()).isEqualTo("success");
        assertThat(randomImageResponse.getMessage())
                .isNotBlank()
                .startsWith("https://images.dog.ceo/")
                .matches("^https?://.*\\.(jpg|jpeg|png|webp)$");
    }
}
