// pages/ProductPage.java
package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductPage {
    private final WebDriver driver;
    private final org.openqa.selenium.support.ui.WebDriverWait wait;

    private final By addToCartBtn = By.cssSelector("#button-cart");
    private final By successAlert = By.cssSelector(".alert-success");

    public ProductPage(WebDriver driver, org.openqa.selenium.support.ui.WebDriverWait wait) {
        this.driver = driver; this.wait = wait;
    }

    public void addToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(successAlert));
    }

    public boolean isSuccessAlertDisplayed() {
        return !driver.findElements(successAlert).isEmpty();
    }
}
