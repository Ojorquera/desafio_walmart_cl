// pages/HomePage.java
package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By searchInput = By.cssSelector("#search input[name='search']");
    private final By searchButton = By.cssSelector("#search button");
    private final By cartButton = By.cssSelector("#cart > button");

    public HomePage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver; this.wait = wait;
    }

    public SearchResultsPage search(String query) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput)).clear();
        driver.findElement(searchInput).sendKeys(query);
        driver.findElement(searchButton).click();
        return new SearchResultsPage(driver, wait);
    }

    public boolean isCartVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cartButton)).isDisplayed();
    }
}

