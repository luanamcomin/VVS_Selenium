package tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import pages.HomePage;

import java.util.List;

public class SearchTest extends BaseTest {

    @Test
    void shouldFindProductsBySearch() {
        HomePage home = new HomePage(driver);
        home.search("computer");

        List<WebElement> results = driver.findElements(By.cssSelector(".product-item .product-title a"));
        Assertions.assertFalse(results.isEmpty(), "Search should return at least one product");
    }
}
