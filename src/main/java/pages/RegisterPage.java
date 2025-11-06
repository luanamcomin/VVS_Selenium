package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class RegisterPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By genderMale = By.id("gender-male");
    private final By firstName = By.id("FirstName");
    private final By lastName = By.id("LastName");
    private final By email = By.id("Email");
    private final By password = By.id("Password");
    private final By confirmPassword = By.id("ConfirmPassword");
    private final By registerButton = By.id("register-button");
    private final By resultMessage = By.cssSelector("div.result");

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(registerButton));
    }

    public void fillForm(String fName, String lName, String mail, String pass) {
        driver.findElement(genderMale).click();
        driver.findElement(firstName).clear();
        driver.findElement(firstName).sendKeys(fName);
        driver.findElement(lastName).clear();
        driver.findElement(lastName).sendKeys(lName);
        driver.findElement(email).clear();
        driver.findElement(email).sendKeys(mail);
        driver.findElement(password).clear();
        driver.findElement(password).sendKeys(pass);
        driver.findElement(confirmPassword).clear();
        driver.findElement(confirmPassword).sendKeys(pass);
    }

    public void submit() {
        driver.findElement(registerButton).click();
    }

    public boolean isRegistrationSuccessful() {
        return wait.until(ExpectedConditions.textToBePresentInElementLocated(resultMessage, "Your registration completed"));
    }
}
