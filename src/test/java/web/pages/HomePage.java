package web.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class HomePage extends BasePage {

    private final By loginNavMenu = By.id("login2");
    private final By logoutNavMenu = By.id("logout2");
    private final By cartNavMenu = By.id("cartur");
    private final By welcomeUserText = By.id("nameofuser");
    private final By laptopsCategory = By.xpath("//a[text()='Laptops']");
    private final By productTitles = By.cssSelector("#tbodyid .card-title a");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void openUrl(String url) {
        driver.get(url);
    }

    public void clickLoginMenu() {
        click(loginNavMenu);
    }

    public void clickLogoutMenu() {
        click(logoutNavMenu);
    }

    public void clickCartMenu() {
        click(cartNavMenu);
    }

    public String getWelcomeMessage() {
        return waitAndFind(welcomeUserText).getText();
    }

    public boolean isLoginMenuDisplayed() {
        return waitAndFind(loginNavMenu).isDisplayed();
    }

    public void clickLaptopsCategory() {
        click(laptopsCategory);
        // Tunggu sampai produk non-laptop (Samsung galaxy s6) hilang dari DOM setelah filter AJAX selesai
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.linkText("Samsung galaxy s6")));
    }

    public List<String> getDisplayedProductNames() {
        List<WebElement> elements = wait.until(
                ExpectedConditions.refreshed(
                        ExpectedConditions.visibilityOfAllElementsLocatedBy(productTitles)
                )
        );
        return elements.stream().map(WebElement::getText).toList();
    }

    public void selectProduct(String productName) {
        click(By.linkText(productName));
    }
}