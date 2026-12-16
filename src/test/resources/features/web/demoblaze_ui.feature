@web
Feature: Demoblaze E-Commerce Web UI Testing

  Background:
    Given user is on the Demoblaze homepage "https://www.demoblaze.com/"

  Scenario: Successful user login with valid credentials
    When user clicks on the "Log in" navigation menu
    And user enters username "testaul01"
    And user enter password "Password123"
    And user clicks the "Log in" submit button
    Then user should see welcome message with their username on the navbar

  Scenario: Login fails with invalid password
    When user clicks on the "Log in" navigation menu
    And user enters username "testaul01"
    And user enter password "Password1234"
    And user clicks the "Log in" submit button
    Then browser alert should appear with message "Wrong password."

  Scenario: Filter products by Laptops category
    When user clicks on the "Laptops" category from the catalog sidebar
    Then browser should only display laptop products

  Scenario: Logout from an existing logged-in account
    Given user is logged in with valid credentials
    When user clicks on the "Log out" button on the navbar
    Then user should be logged out
    And the "Log out" button on the navbar should change back to "Log in"

  Scenario: Delete a product from the shopping cart
    Given user has added product "Samsung galaxy s6" to the cart
    And user navigates to the "Cart" page
    When user clicks the "Delete" link for "Samsung galaxy s6"
    Then "Samsung galaxy s6" should be removed from the cart list

  Scenario: Add a product to the shopping cart and place an order
    When user selects product "Samsung galaxy s6" from the catalog
    And user clicks "Add to cart" button
    And user accepts the product added confirmation alert
    And user navigates to the "Cart" page
    Then "Samsung galaxy s6" should be displayed in the cart list
    When user clicks "Place Order" and fills in the checkout form
    And user clicks "Purchase"
    Then confirmation modal with message "Thank you for your purchase!" should be displayed