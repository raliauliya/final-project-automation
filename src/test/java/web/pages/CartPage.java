package web.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CartPage extends BasePage {

    private final By totalPriceText = By.id("totalp");
    private final By placeOrderButton = By.xpath("//button[text()='Place Order']");

    // Form Checkout Locators
    private final By nameInput = By.id("name");
    private final By countryInput = By.id("country");
    private final By cityInput = By.id("city");
    private final By cardInput = By.id("card");
    private final By monthInput = By.id("month");
    private final By yearInput = By.id("year");
    private final By purchaseButton = By.xpath("//button[text()='Purchase']");
    private final By confirmationHeader = By.cssSelector(".sweet-alert h2");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean isProductInCart(String productName) {
        By productLocator = By.xpath("//tbody[@id='tbodyid']//td[text()='" + productName + "']");
        return waitAndFind(productLocator).isDisplayed();
    }

    public boolean isProductRemovedFromCart(String productName) {
        By productLocator = By.xpath("//tbody[@id='tbodyid']//td[text()='" + productName + "']");
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(productLocator));
    }

    public void clickDeleteProduct(String productName) {
        By deleteLink = By.xpath("//td[text()='" + productName + "']/following-sibling::td/a[text()='Delete']");
        click(deleteLink);
    }

    public int getTotalPrice() {
        String text = waitAndFind(totalPriceText).getText().trim();
        return text.isEmpty() ? 0 : Integer.parseInt(text);
    }

    public void waitUntilTotalPriceChangesFrom(int previousPrice) {
        wait.until(driver -> {
            String currentText = driver.findElement(totalPriceText).getText().trim();
            int currentPrice = currentText.isEmpty() ? 0 : Integer.parseInt(currentText);
            return currentPrice != previousPrice;
        });
    }

    public void fillCheckoutFormAndOpenModal(String name, String country, String city, String card, String month, String year) {
        click(placeOrderButton);
        type(nameInput, name);
        type(countryInput, country);
        type(cityInput, city);
        type(cardInput, card);
        type(monthInput, month);
        type(yearInput, year);
    }

    public void clickPurchase() {
        click(purchaseButton);
    }

    public String getPurchaseConfirmationMessage() {
        return waitAndFind(confirmationHeader).getText();
    }
}