package driver;

import healer.GeminiHealer;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ConfigReader;
import utils.XPathUtils;

import java.time.Duration;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class SelfHealingDriver {

    private final WebDriver driver;
    private final boolean healingEnabled;
    private final GeminiHealer healer;
    private final WebDriverWait wait;

    // In-memory cache: avoids repeated Gemini calls for same broken locator on same page
    private final Map<String, By> cache = new ConcurrentHashMap<>();

    public SelfHealingDriver(WebDriver driver) {
        this.driver = driver;
        this.healingEnabled = ConfigReader.isHealingEnabled();
        this.healer = new GeminiHealer();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void get(String url) {
        driver.get(url);
    }

    public WebElement findElement(By locator, String intentDescription) {
        try {
            return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        } catch (TimeoutException | NoSuchElementException original) {

            if (!healingEnabled || locator == null || !locator.toString().startsWith("By.xpath:")) {
                throw original;
            }

            String brokenXpath = XPathUtils.extractXPath(locator);
            String key = driver.getCurrentUrl() + "||" + brokenXpath;

            try {
                By healedLocator = cache.get(key);
                if (healedLocator == null) {
                    System.out.println("⚠ Broken XPath detected: " + locator);
                    healedLocator = healer.heal(brokenXpath, driver.getPageSource(), intentDescription);
                    cache.put(key, healedLocator);
                }
                return wait.until(ExpectedConditions.presenceOfElementLocated(healedLocator));
            } catch (Exception healingFailure) {
                // Fail-safe: do not crash framework due to AI problems.
                System.out.println("❌ Healing failed, returning original failure: " + healingFailure.getMessage());
                throw original;
            }
        }
    }

    public WebElement findElement(By locator) {
        return findElement(locator, null);
    }

    public void quit() {
        driver.quit();
    }
}
