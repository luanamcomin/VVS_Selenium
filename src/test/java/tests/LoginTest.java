package tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import pages.HomePage;
import pages.LoginPage;
import pages.RegisterPage;

import java.util.UUID;

public class LoginTest extends BaseTest {

    @Test
    void shouldLoginWithValidUser() {
        HomePage home = new HomePage(driver);

        RegisterPage register = home.goToRegister();
        String unique = UUID.randomUUID().toString().substring(0, 8);
        String email = "user_" + unique + "@example.com";
        String password = "P@ssw0rd!";
        register.fillForm("Test", "User", email, password);
        register.submit();
        Assertions.assertTrue(home.isLoggedIn(), "User should be logged in after registration");

        home.logout();
        Assertions.assertFalse(home.isLoggedIn(), "User should be logged out");

        LoginPage login = home.goToLogin();
        login.login(email, password);

        Assertions.assertTrue(home.isLoggedIn(), "User should be logged in after login");
    }
}
