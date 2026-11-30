package com.depi.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.function.Function;

/** All explicit waits live here. Timeout comes from config.properties (explicitWait). */
public class WaitUtils {
    private final WebDriverWait wait;

    public WaitUtils(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getInt("explicitWait")));
    }

    public WebElement forVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public List<WebElement> forAllVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }

    public WebElement forClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public boolean forInvisible(By locator) {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public boolean forUrlContains(String fragment) {
        return wait.until(ExpectedConditions.urlContains(fragment));
    }

    /** Waits for any custom condition (e.g. an element attribute changing). */
    public <T> T forCondition(Function<WebDriver, T> condition) {
        return wait.until(condition);
    }

    /** Returns false instead of throwing when the element never appears. */
    public boolean isVisible(By locator) {
        try {
            return forVisible(locator).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }
}
