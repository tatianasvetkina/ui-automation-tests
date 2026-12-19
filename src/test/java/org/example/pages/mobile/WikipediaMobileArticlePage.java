package org.example.pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WikipediaMobileArticlePage {

    private final WebDriverWait wait;

    private final By contentsButton =
            AppiumBy.id("org.wikipedia:id/page_contents");

    public WikipediaMobileArticlePage(AndroidDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(60));
    }

    public boolean isArticleTitleDisplayed(String title) {

        By heading = By.xpath(
                "//*[@resource-id='org.wikipedia:id/page_contents_container']" +
                        "//*[@text='" + title + "']"
        );

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(heading)
        ).isDisplayed();
    }

    public void openContents() {
        wait.until(
                ExpectedConditions.elementToBeClickable(contentsButton)
        ).click();
    }

    public boolean isContentsSectionDisplayed(String section) {

        By contentsList =
                AppiumBy.id("org.wikipedia:id/toc_list");

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(contentsList)
        );

        By sectionLocator = AppiumBy.androidUIAutomator(
                "new UiSelector()" +
                        ".resourceId(\"org.wikipedia:id/page_toc_item_text\")" +
                        ".text(\"" + section + "\")"
        );

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(sectionLocator)
        ).isDisplayed();
    }
}