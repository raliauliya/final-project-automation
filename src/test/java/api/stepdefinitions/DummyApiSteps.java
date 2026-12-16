package api.stepdefinitions;

import io.cucumber.java.en.*;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.JSONObject;
import org.junit.Assert;

import java.util.List;
import java.util.UUID;

public class DummyApiSteps {
    private RequestSpecification request;
    private Response response;
    private static String createdUserId;

    @Given("user sets base URI to {string}")
    public void userSetsBaseUri(String baseUri) {
        RestAssured.baseURI = baseUri;
        request = RestAssured.given().header("Content-Type", "application/json");
    }

    @And("user sets header {string} with value {string}")
    public void userSetsHeader(String key, String value) {
        request.header(key, value);
    }

    @When("user sends a POST request to {string} with valid user payload")
    public void userSendsPostRequest(String endpoint) {
        String randomEmail = "putri." + UUID.randomUUID().toString().substring(0, 6) + "@example.com";
        JSONObject payload = new JSONObject();
        payload.put("firstName", "Budi");
        payload.put("lastName", "Santoso");
        payload.put("email", randomEmail);

        response = request.body(payload.toString()).post(endpoint);
    }

    @Then("response status code should be {int}")
    public void verifyStatusCode(int expectedStatusCode) {
        Assert.assertEquals(expectedStatusCode, response.getStatusCode());
    }

    @And("response body should contain the created user details")
    public void verifyCreatedUserDetails() {
        Assert.assertEquals("Budi", response.jsonPath().getString("firstName"));
        Assert.assertNotNull(response.jsonPath().getString("id"));
    }

    @And("user saves the created user ID")
    public void saveCreatedUserId() {
        createdUserId = response.jsonPath().getString("id");
        Assert.assertNotNull(createdUserId);
    }

    @When("user sends a GET request to {string}")
    public void userSendsGetRequest(String endpoint) {
        String resolvedEndpoint = endpoint.replace("{createdUserId}", createdUserId != null ? createdUserId : "");
        response = request.get(resolvedEndpoint);
    }

    @And("response body should match the user ID")
    public void verifyUserIdMatch() {
        Assert.assertEquals(createdUserId, response.jsonPath().getString("id"));
    }

    @When("user sends a PUT request to {string} with updated firstName {string}")
    public void userSendsPutRequest(String endpoint, String updatedName) {
        String resolvedEndpoint = endpoint.replace("{createdUserId}", createdUserId);
        JSONObject payload = new JSONObject();
        payload.put("firstName", updatedName);

        response = request.body(payload.toString()).put(resolvedEndpoint);
    }

    @And("response body {string} should be {string}")
    public void verifyResponseField(String field, String expectedValue) {
        Assert.assertEquals(expectedValue, response.jsonPath().getString(field));
    }

    @When("user sends a DELETE request to {string}")
    public void userSendsDeleteRequest(String endpoint) {
        String resolvedEndpoint = endpoint.replace("{createdUserId}", createdUserId);
        response = request.delete(resolvedEndpoint);
    }

    @And("response body {string} should match the deleted user ID")
    public void verifyDeletedUserId(String field) {
        Assert.assertEquals(createdUserId, response.jsonPath().getString(field));
    }

    @And("response body should contain a non-empty list of tags")
    public void verifyNonEmptyTags() {
        List<String> tags = response.jsonPath().getList("data");
        Assert.assertNotNull(tags);
        Assert.assertFalse(tags.isEmpty());
    }
}
