package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {
    private final WebDriver driver;

    private final By cartRows = By.cssSelector(".cart-item-row, table.cart tbody tr");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean hasItems() {
        return driver.findElements(cartRows).size() > 0;
    }
}
