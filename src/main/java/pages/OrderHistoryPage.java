package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.util.List;

public class OrderHistoryPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By historyTable = By.cssSelector(".table.table-bordered.table-hover");
    private final By orderRows = By.cssSelector(".table.table-bordered.table-hover tbody tr");
    private final By orderStatusCell = By.cssSelector("tbody tr:first-child td:nth-child(4)"); // Ajusta según tu HTML
    private final By logoutLink = By.linkText("Logout");
    private final By orderHistoryLink = By.linkText("Order History");

    public OrderHistoryPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void navigateToOrderHistory() {
        wait.until(ExpectedConditions.elementToBeClickable(orderHistoryLink)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(historyTable));
    }

    public boolean validateOrderStatus(String expectedStatus) {
        WebElement statusElement = wait.until(ExpectedConditions.visibilityOfElementLocated(orderStatusCell));
        String actualStatus = statusElement.getText().trim();
        return actualStatus.equalsIgnoreCase(expectedStatus);
    }

    public void logout() {
        wait.until(ExpectedConditions.elementToBeClickable(logoutLink)).click();
    }

    public boolean isHistoryTableVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(historyTable)).isDisplayed();
    }

    public boolean hasAtLeastOneOrder() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(orderRows));
        List<WebElement> rows = driver.findElements(orderRows);
        return !rows.isEmpty();
    }
}
