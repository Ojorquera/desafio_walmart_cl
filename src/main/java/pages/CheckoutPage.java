package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

public class CheckoutPage {
    private final WebDriver driver;
    private final org.openqa.selenium.support.ui.WebDriverWait wait;

    private final By checkoutHeader = By.cssSelector("#content h1");
    private final By guestRadio = By.cssSelector("input[name='account'][value='guest']");
    private final By registeredRadio = By.cssSelector("input[name='account'][value='register']");
    private final By continueAccountBtn = By.id("button-account");

    public CheckoutPage(WebDriver driver, org.openqa.selenium.support.ui.WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public boolean isCheckoutLoaded() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(checkoutHeader)).isDisplayed();
    }

    public void selectGuestCheckoutIfPresent() {
        if (!driver.findElements(guestRadio).isEmpty()) {
            driver.findElement(guestRadio).click();
            driver.findElement(continueAccountBtn).click();
        }
    }

    public void selectRegisteredCheckoutIfPresent() {
        if (!driver.findElements(registeredRadio).isEmpty()) {
            driver.findElement(registeredRadio).click();
            driver.findElement(continueAccountBtn).click();
        }
    }

    public void fillShippingAndPayment() throws InterruptedException {
        Thread.sleep(1000);

        // Datos de billing
        if (!driver.findElement(By.name("payment_address")).isSelected()) {
            driver.findElement(By.id("input-payment-firstname")).sendKeys("Olga");
            driver.findElement(By.id("input-payment-lastname")).sendKeys("Jorquera");
            driver.findElement(By.id("input-payment-address-1")).sendKeys("Villaseca 241 casa 13");
            driver.findElement(By.id("input-payment-city")).sendKeys("Buin");
            driver.findElement(By.id("input-payment-postcode")).sendKeys("00000000");
            // Tomo una ciudad cualquiera
            Select select = new Select(driver.findElement(By.id("input-payment-zone")));
            select.selectByIndex(1);
        }
        scrollAndClick(driver.findElement(By.id("button-payment-address")));

        // Completar los datos de delivery
        Thread.sleep(1000);
        scrollAndClick(driver.findElement(By.id("button-shipping-address")));

        // Completar los datos del delivery method
        Thread.sleep(1000);
        scrollAndClick(driver.findElement(By.id("button-shipping-method")));

        // Completar los datos de payment method
        Thread.sleep(1000);
        scrollAndClick(driver.findElement(By.name("agree")));
        scrollAndClick(driver.findElement(By.id("button-payment-method")));

        // Confirmar Orden
        Thread.sleep(1000);
        scrollAndClick(driver.findElement(By.id("button-confirm")));
    }

    public boolean isOrderConfirmed() {
        By confirmationMessage = By.cssSelector("#content h1");
        return wait.until(ExpectedConditions.textToBePresentInElementLocated(confirmationMessage, "Your order has been placed!"));
    }

    // Método utilitario para hacer scroll y clic con manejo de interrupciones
    private void scrollAndClick(WebElement element) throws InterruptedException {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        Thread.sleep(1000); // opcional: espera para evitar problemas de renderizado
        element.click();
    }
}
