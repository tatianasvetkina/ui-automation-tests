package org.example.pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WikipediaMobileHomePage {

    private final WebDriverWait wait;

    private final By homeTab = AppiumBy.androidUIAutomator(
            "new UiSelector().text(\"Home\")"
    );

    private final By searchTab = By.xpath(
            "//*[@resource-id='org.wikipedia:id/main_nav_bar']" +
                    "//*[@text='Search']"
    );

    public WikipediaMobileHomePage(AndroidDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    public boolean isHomeDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(homeTab)
        ).isDisplayed();
    }

    public boolean isSearchDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(searchTab)
        ).isDisplayed();
    }

    public void openSearch() {
        wait.until(
                ExpectedConditions.elementToBeClickable(searchTab)
        ).click();
    }
}