// pages/SearchResultsPage.java
package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class SearchResultsPage {
    private final WebDriver driver;
    private final org.openqa.selenium.support.ui.WebDriverWait wait;

    private final By productTitles = By.cssSelector(".product-layout .caption a");
    private final By addToCartButtons = By.cssSelector(".product-layout button[onclick*='cart.add']");

    public SearchResultsPage(WebDriver driver, org.openqa.selenium.support.ui.WebDriverWait wait) {
        this.driver = driver; this.wait = wait;
    }

    public int resultCount() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(productTitles));
        List<WebElement> products = driver.findElements(productTitles);
        return products.size();
    }

    public ProductPage openResultByIndex(int index) {
        List<WebElement> products = driver.findElements(productTitles);
        products.get(index).click();
        return new ProductPage(driver, wait);
    }

    public void addFirstResultToCart() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(addToCartButtons));
        driver.findElements(addToCartButtons).get(0).click();
    }
}
