package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Selectores estables generados manualmente
    private final By emailInput = By.id("input-email");
    private final By passwordInput = By.id("input-password");
    private final By loginButton = By.cssSelector("input[type='submit'][value='Login']");
    private final By loginCheckoutButton = By.cssSelector("input[type='button'][value='Login']");
    private final By forgottenPasswordLink = By.linkText("Forgotten Password");

    public LoginPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    // Abrir la página de login
    public LoginPage open() {
        driver.get("https://opencart.abstracta.us/index.php?route=account/login");
        return this;
    }

    // Hacer login con usuario existente
    public AccountPage login(String email, String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput)).sendKeys(email);
        driver.findElement(passwordInput).sendKeys(password);
        driver.findElement(loginButton).click();
        return new AccountPage(driver, wait);
    }

    public AccountPage loginCheckout(String email, String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput)).sendKeys(email);
        driver.findElement(passwordInput).sendKeys(password);
        driver.findElement(loginCheckoutButton).click();
        return new AccountPage(driver, wait);
    }

    // Acceder a recuperación de contraseña
    public PasswordRecoveryPage goToForgottenPassword() {
        wait.until(ExpectedConditions.elementToBeClickable(forgottenPasswordLink)).click();
        return new PasswordRecoveryPage(driver, wait);
    }
}
