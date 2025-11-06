package tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import pages.CartPage;
import pages.HomePage;
import pages.ProductPage;

import java.util.List;

public class AddToCartTest extends BaseTest {

    @Test
    void shouldAddProductToCart() {
        HomePage home = new HomePage(driver);
        home.search("computer");

        List<WebElement> results = driver.findElements(By.cssSelector(".product-item .product-title a"));
        Assertions.assertFalse(results.isEmpty(), "There should be at least one product in search results");
        results.get(0).click();

        ProductPage product = new ProductPage(driver);
        product.addToCart();

        CartPage cart = home.goToCart();
        Assertions.assertTrue(cart.hasItems(), "Cart should have at least one item");
    }
}
