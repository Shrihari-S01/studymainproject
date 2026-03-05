package com.vbbank.utils;

import org.openqa.selenium.By;

public final class Locators {
    private Locators() {}
    public static By testId(String id) {
        return By.xpath("//*[@data-testid='" + id + "']");
    }
}
