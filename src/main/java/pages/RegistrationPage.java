// pages/RegistrationPage.java 11.13
package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class RegistrationPage {
    private final WebDriver driver;
    private final org.openqa.selenium.support.ui.WebDriverWait wait;

    private final By myAccountMenu = By.cssSelector("a[title='My Account']");
    private final By registerLink = By.linkText("Register");

    private final By firstName = By.id("input-firstname");
    private final By lastName = By.id("input-lastname");
    private final By email = By.id("input-email");
    private final By telephone = By.id("input-telephone");
    private final By password = By.id("input-password");
    private final By confirm = By.id("input-confirm");
    private final By privacyPolicy = By.name("agree");
    private final By continueBtn = By.cssSelector("input[type='submit'][value='Continue']");
    private final By successMessage = By.cssSelector("#content p");

    public RegistrationPage(WebDriver driver, org.openqa.selenium.support.ui.WebDriverWait wait) {
        this.driver = driver; this.wait = wait;
    }

    public RegistrationPage open() {
        wait.until(ExpectedConditions.elementToBeClickable(myAccountMenu)).click();
        wait.until(ExpectedConditions.elementToBeClickable(registerLink)).click();
        return this;
    }

    public void register(String fn, String ln, String mail, String phone, String pass) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstName)).sendKeys(fn);
        driver.findElement(lastName).sendKeys(ln);
        driver.findElement(email).sendKeys(mail);
        driver.findElement(telephone).sendKeys(phone);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(confirm).sendKeys(pass);
        driver.findElement(privacyPolicy).click();
        driver.findElement(continueBtn).click();
    }

    public boolean isSuccess() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage))
                .getText().toLowerCase().contains("your new account has been successfully created");
    }
}

