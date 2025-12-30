package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AccountPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By accountHeader = By.cssSelector("#content h2"); // Header de cuenta
    private final By cartButton = By.cssSelector("#cart > button");
    private final By editAccountLink = By.linkText("Edit Account");
    private final By orderHistoryLink = By.linkText("Order History");

    public AccountPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public boolean isAccountHeaderVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(accountHeader)).isDisplayed();
    }

    public boolean isCartVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cartButton)).isDisplayed();
    }

    public void goToEditAccount() {
        wait.until(ExpectedConditions.elementToBeClickable(editAccountLink)).click();
    }

    public OrderHistoryPage goToOrderHistory() {
        wait.until(ExpectedConditions.elementToBeClickable(orderHistoryLink)).click();
        return new OrderHistoryPage(driver, wait);
    }

    // Métodos para actualizar perfil
    private final By firstNameInput = By.id("input-firstname");
    private final By lastNameInput = By.id("input-lastname");
    private final By telephoneInput = By.id("input-telephone");
    private final By continueBtn = By.cssSelector("input[type='submit'][value='Continue']");
    private final By successMessage = By.cssSelector(".alert-success");

    public void updateProfile(String firstName, String lastName, String telephone) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameInput)).clear();
        driver.findElement(firstNameInput).sendKeys(firstName);
        driver.findElement(lastNameInput).clear();
        driver.findElement(lastNameInput).sendKeys(lastName);
        driver.findElement(telephoneInput).clear();
        driver.findElement(telephoneInput).sendKeys(telephone);
    }

    public void saveChanges() {
        driver.findElement(continueBtn).click();
    }

    public boolean isUpdateSuccessVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage)).isDisplayed();
    }

    public String getFirstName() {
        return driver.findElement(firstNameInput).getAttribute("value");
    }
}
