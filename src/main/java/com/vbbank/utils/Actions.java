package com.vbbank.utils;

import com.vbbank.core.SmartWaits;
import org.openqa.selenium.By;

public class Actions {

    private final SmartWaits waits;

    public Actions(SmartWaits waits) {
        this.waits = waits;
    }

    public void click(By locator) {
        waits.clickable(locator).click();
    }

    public void type(By locator, String text) {
        var el = waits.visible(locator);
        el.clear();
        el.sendKeys(text);
    }

    public boolean present(By locator) {
        return waits.present(locator);
    }
}
