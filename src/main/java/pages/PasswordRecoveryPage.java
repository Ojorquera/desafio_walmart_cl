package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PasswordRecoveryPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By emailInput = By.id("input-email");
    private final By continueBtn = By.cssSelector("input[type='submit'][value='Continue']");
    private final By confirmationMessage = By.cssSelector("#content p");

    public PasswordRecoveryPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void submitEmail(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput)).sendKeys(email);
        driver.findElement(continueBtn).click();
    }

    public boolean isConfirmationMessageVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(confirmationMessage)).isDisplayed();
    }
}
