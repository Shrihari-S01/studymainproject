package com.vbbank.core;

import driver.SelfHealingDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Single wait class.
 * - Normal wait first
 * - If timeout and locator is XPath => Self-heal using Gemini
 */
public class SmartWaits {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final SelfHealingDriver healingDriver;

    public SmartWaits(WebDriver driver, SelfHealingDriver healingDriver) {
        this.driver = driver;
        this.healingDriver = healingDriver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(Config.waitSeconds()));
    }

    private boolean isXpath(By locator) {
        return locator != null && locator.toString().startsWith("By.xpath:");
    }

    public WebElement visible(By locator) {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        } catch (TimeoutException e) {
            if (!isXpath(locator)) throw e;
            String intent = IntentContext.getOrDefault("Find element: " + locator);
            WebElement healed = healingDriver.findElement(locator, intent);
            return wait.until(ExpectedConditions.visibilityOf(healed));
        }
    }

    public WebElement clickable(By locator) {
        try {
            return wait.until(ExpectedConditions.elementToBeClickable(locator));
        } catch (TimeoutException e) {
            if (!isXpath(locator)) throw e;
            String intent = IntentContext.getOrDefault("Click element: " + locator);
            WebElement healed = healingDriver.findElement(locator, intent);
            return wait.until(ExpectedConditions.elementToBeClickable(healed));
        }
    }

    public boolean present(By locator) {
        return !driver.findElements(locator).isEmpty();
    }

    public void urlContainsEither(String a, String b) {
        wait.until(d -> d.getCurrentUrl().contains(a) || d.getCurrentUrl().contains(b));
    }

    public void urlNotContains(String part) {
        wait.until(d -> !d.getCurrentUrl().contains(part));
    }

    public WebDriver driver() { return driver; }
}
