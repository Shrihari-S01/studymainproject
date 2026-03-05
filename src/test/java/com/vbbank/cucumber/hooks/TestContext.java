package com.vbbank.cucumber.hooks;

import com.vbbank.core.DriverFactory;
import com.vbbank.core.IntentContext;
import com.vbbank.core.SmartWaits;
import driver.SelfHealingDriver;
import org.openqa.selenium.WebDriver;

public class TestContext {
    public WebDriver driver;
    public SelfHealingDriver healingDriver;
    public SmartWaits waits;

    public void start() throws Exception {
        driver = DriverFactory.newChrome();
        healingDriver = new SelfHealingDriver(driver);
        waits = new SmartWaits(driver, healingDriver);
    }

    public void stop() {
        try {
            if (driver != null) driver.quit();
        } finally {
            IntentContext.clear();
        }
    }
}
