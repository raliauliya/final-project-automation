package web.stepdefinitions;

import io.cucumber.java.en.*;
import org.junit.Assert;
import web.pages.*;

import java.util.List;

public class DemoBlazeSteps {
    private final HomePage homePage = new HomePage(Hooks.driver);
    private final LoginModalPage loginModalPage = new LoginModalPage(Hooks.driver);
    private final ProductDetailPage productDetailPage = new ProductDetailPage(Hooks.driver);
    private final CartPage cartPage = new CartPage(Hooks.driver);

    // akun yang sudah  registrasi di https://www.demoblaze.com/
    private String currentUsername = "testaul01";
    private final String VALID_PASS = "Password123";
    private int initialCartTotal = 0;

    @Given("user is on the Demoblaze homepage {string}")
    public void userIsOnHomepage(String url) {
        homePage.openUrl(url);
    }

    @When("user clicks on the {string} navigation menu")
    public void userClicksNavMenu(String menu) {
        if (menu.equalsIgnoreCase("Log in")) {
            homePage.clickLoginMenu();
        }
    }

    @And("user enters username {string}")
    public void userEntersUsername(String username) {
        this.currentUsername = username;
        loginModalPage.enterUsername(username);
    }

    @And("user enter password {string}")
    public void userEnterPassword(String password) {
        loginModalPage.enterPassword(password);
    }

    @And("user enters valid username and wrong password")
    public void userEntersWrongPassword() {
        loginModalPage.enterUsername(currentUsername);
        loginModalPage.enterPassword("WrongPass999!");
    }

    @And("user clicks the {string} submit button")
    public void userClicksLoginSubmit(String buttonText) {
        loginModalPage.clickLoginButton();
    }

    @Then("user should see welcome message with their username on the navbar")
    public void verifyWelcomeMessage() {
        String welcomeText = homePage.getWelcomeMessage();
        Assert.assertTrue(welcomeText.contains("Welcome " + currentUsername));
    }

    @Then("browser alert should appear with message {string}")
    public void verifyAlertMessage(String expectedAlert) {
        String actualAlert = loginModalPage.getAlertTextAndAccept();
        Assert.assertEquals(expectedAlert, actualAlert);
    }

    @When("user clicks on the {string} category from the catalog sidebar")
    public void userClicksLaptopsCategory(String category) {
        if (category.equalsIgnoreCase("Laptops")) {
            homePage.clickLaptopsCategory();
        }
    }

    @Then("browser should only display laptop products")
    public void verifyOnlyLaptopsDisplayed() {
        List<String> displayedProducts = homePage.getDisplayedProductNames();
        Assert.assertFalse(displayedProducts.isEmpty());
        // Memastikan produk non-laptop tidak muncul
        Assert.assertFalse(displayedProducts.contains("Samsung galaxy s6"));
        Assert.assertFalse(displayedProducts.contains("Nokia lumia 1520"));
    }

    @Given("user is logged in with valid credentials")
    public void userIsLoggedIn() {
        homePage.clickLoginMenu();
        loginModalPage.enterUsername(currentUsername);
        loginModalPage.enterPassword(VALID_PASS);
        loginModalPage.clickLoginButton();
        homePage.getWelcomeMessage();
    }

    @When("user clicks on the {string} button on the navbar")
    public void userClicksLogoutButton(String button) {
        homePage.clickLogoutMenu();
    }

    @Then("user should be logged out")
    public void verifyUserLoggedOut() {
        Assert.assertTrue(homePage.isLoginMenuDisplayed());
    }

    @And("the {string} button on the navbar should change back to {string}")
    public void verifyLoginButtonRestored(String oldBtn, String newBtn) {
        Assert.assertTrue(homePage.isLoginMenuDisplayed());
    }

    @Given("user has added product {string} to the cart")
    public void userHasAddedProductToCart(String productName) {
        homePage.selectProduct(productName);
        productDetailPage.clickAddToCart();
        productDetailPage.getAlertTextAndAccept();
    }

    @When("user selects product {string} from the catalog")
    public void userSelectsProduct(String productName) {
        homePage.selectProduct(productName);
    }

    @And("user clicks {string} button")
    public void userClicksAddToCart(String btn) {
        productDetailPage.clickAddToCart();
    }

    @And("user accepts the product added confirmation alert")
    public void userAcceptsProductAlert() {
        String alertMsg = productDetailPage.getAlertTextAndAccept();
        Assert.assertEquals("Product added", alertMsg);
    }

    @And("user navigates to the {string} page")
    public void userNavigatesToCartPage(String page) {
        homePage.clickCartMenu();
    }

    @Then("{string} should be displayed in the cart list")
    public void verifyProductInCart(String productName) {
        Assert.assertTrue(cartPage.isProductInCart(productName));
    }

    @When("user clicks the {string} link for {string}")
    public void userClicksDeleteForProduct(String action, String productName) {
        initialCartTotal = cartPage.getTotalPrice();
        cartPage.clickDeleteProduct(productName);
    }

    @Then("{string} should be removed from the cart list")
    public void verifyProductRemoved(String productName) {
        Assert.assertTrue(cartPage.isProductRemovedFromCart(productName));
    }

    @And("the total price should be updated accordingly")
    public void verifyTotalPriceUpdated() {
        cartPage.waitUntilTotalPriceChangesFrom(initialCartTotal);
        int updatedTotal = cartPage.getTotalPrice();
        Assert.assertTrue(updatedTotal < initialCartTotal);
    }

    @When("user clicks {string} and fills in the checkout form")
    public void userFillsCheckoutForm(String btn) {
        cartPage.fillCheckoutFormAndOpenModal(
                "Putri Auliya",
                "Indonesia",
                "Bekasi",
                "4111222233334444",
                "12",
                "2026"
        );
    }

    @And("user clicks {string}")
    public void userClicksPurchase(String btn) {
        cartPage.clickPurchase();
    }

    @Then("confirmation modal with message {string} should be displayed")
    public void verifyPurchaseConfirmation(String expectedMsg) {
        Assert.assertEquals(expectedMsg, cartPage.getPurchaseConfirmationMessage());
    }
}
