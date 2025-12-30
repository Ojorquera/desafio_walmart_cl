// tests/BaseTest.java
package tests;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;
import utils.Config;
import utils.DriverFactory;

import java.time.Duration;

public abstract class BaseTest {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected String baseUrl = Config.get("baseUrl");

    @BeforeMethod
    public void setUp() {
        driver = DriverFactory.createDriver(Config.get("browser"));
        wait = new WebDriverWait(driver, Duration.ofSeconds(Long.parseLong(Config.get("explicitWait"))));
        driver.get(baseUrl);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}
