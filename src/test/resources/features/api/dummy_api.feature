@api
Feature: DummyAPI User and Tag Management

  Background:
    Given user sets base URI to "https://dummyapi.io/data/v1"
    And user sets header "app-id" with value "63a804408eb0cb069b57e43a"

  Scenario: Create a new user
    When user sends a POST request to "/user/create" with valid user payload
    Then response status code should be 200
    And response body should contain the created user details
    And user saves the created user ID

  Scenario: Get user by ID
    When user sends a GET request to "/user/{createdUserId}"
    Then response status code should be 200
    And response body should match the user ID

  Scenario: Update existing user
    When user sends a PUT request to "/user/{createdUserId}" with updated firstName "BudiUpdated"
    Then response status code should be 200
    And response body "firstName" should be "BudiUpdated"

  Scenario: Delete user
    When user sends a DELETE request to "/user/{createdUserId}"
    Then response status code should be 200
    And response body "id" should match the deleted user ID

  Scenario: Get list of tags
    When user sends a GET request to "/tag"
    Then response status code should be 200
    And response body should contain a non-empty list of tags