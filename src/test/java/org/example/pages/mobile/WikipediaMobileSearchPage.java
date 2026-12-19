package org.example.pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WikipediaMobileSearchPage {

    private final AndroidDriver driver;
    private final WebDriverWait wait;

    private final By searchCard =
            AppiumBy.id("org.wikipedia:id/search_text_view");

    private final By searchInput =
            AppiumBy.id("org.wikipedia:id/search_src_text");

    private final By closeHint =
            AppiumBy.accessibilityId("Close");

    public WikipediaMobileSearchPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(40));
    }

    public void search(String query) {

        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(searchCard),
                ExpectedConditions.visibilityOfElementLocated(closeHint)
        ));

        for (WebElement element : driver.findElements(closeHint)) {
            if (element.isDisplayed()) {
                element.click();
                break;
            }
        }

        wait.until(
                ExpectedConditions.elementToBeClickable(searchCard)
        ).click();

        WebElement input = wait.until(
                ExpectedConditions.visibilityOfElementLocated(searchInput)
        );

        input.clear();
        input.sendKeys(query);
    }

    private By resultByTitle(String title) {
        return By.xpath(
                "//*[@resource-id='org.wikipedia:id/fragment_search_results']" +
                        "//*[@text='" + title + "']"
        );
    }

    public boolean isResultDisplayed(String title) {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        resultByTitle(title)
                )
        ).isDisplayed();
    }

    public void openResult(String title) {
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        resultByTitle(title)
                )
        ).click();
    }
}