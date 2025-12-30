package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.ArrayList;
import java.util.List;

public class CartPage {
    private final WebDriver driver;
    private final org.openqa.selenium.support.ui.WebDriverWait wait;

    private final By cartDropdownBtn = By.cssSelector("#cart > button");
    private final By viewCartLink = By.cssSelector("#cart a[href*='checkout/cart']");
    private final By checkoutBtn = By.linkText("Checkout");
    private final By cartTable = By.cssSelector("div#content table.table");
    private final By cartRows = By.cssSelector("div#content table.table tbody tr");

    public CartPage(WebDriver driver, org.openqa.selenium.support.ui.WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public CartPage openCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartDropdownBtn)).click();
        wait.until(ExpectedConditions.elementToBeClickable(viewCartLink)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartTable));
        return this;
    }

    public CheckoutPage goToCheckout() {
        wait.until(ExpectedConditions.elementToBeClickable(checkoutBtn)).click();
        return new CheckoutPage(driver, wait);
    }

    public boolean validateCartItems(String[] expectedItems) {
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(cartRows));
        List<WebElement> rows = driver.findElements(cartRows);

        List<String> actualItems = new ArrayList<>();
        for (WebElement row : rows) {
            try {
                String productName = row.findElement(By.cssSelector("td:nth-child(2) a")).getText().trim();
                actualItems.add(productName);
            } catch (NoSuchElementException ignored) {}
        }

        for (String expected : expectedItems) {
            if (!actualItems.contains(expected)) {
                return false;
            }
        }
        return true;
    }
}
