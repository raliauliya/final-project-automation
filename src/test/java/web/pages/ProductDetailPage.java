package web.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductDetailPage extends BasePage {

    private final By addToCartButton = By.xpath("//a[text()='Add to cart']");

    public ProductDetailPage(WebDriver driver) {
        super(driver);
    }

    public void clickAddToCart() {
        click(addToCartButton);
    }
}