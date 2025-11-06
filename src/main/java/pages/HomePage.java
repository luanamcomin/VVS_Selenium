package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class HomePage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By loginLink = By.cssSelector("a.ico-login");
    private final By registerLink = By.cssSelector("a.ico-register");
    private final By logoutLink = By.cssSelector("a.ico-logout");
    private final By accountLink = By.cssSelector("a.account");
    private final By cartLink = By.cssSelector("a.ico-cart");

    private final By searchInput = By.id("small-searchterms");
    private final By searchButton = By.cssSelector("input.button-1.search-box-button");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isLoggedIn() {
        return driver.findElements(accountLink).size() > 0;
    }

    public LoginPage goToLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(loginLink)).click();
        return new LoginPage(driver);
    }

    public RegisterPage goToRegister() {
        wait.until(ExpectedConditions.elementToBeClickable(registerLink)).click();
        return new RegisterPage(driver);
    }

    public CartPage goToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartLink)).click();
        return new CartPage(driver);
    }

    public void logout() {
        wait.until(ExpectedConditions.elementToBeClickable(logoutLink)).click();
    }

    public void search(String query) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput));
        input.clear();
        input.sendKeys(query);
        driver.findElement(searchButton).click();
    }
}
