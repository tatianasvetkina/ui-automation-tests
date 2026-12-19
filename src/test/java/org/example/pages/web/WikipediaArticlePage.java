package org.example.pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WikipediaArticlePage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By articleHeading = By.id("firstHeading");

    public WikipediaArticlePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public String getArticleHeading() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(articleHeading)
        ).getText();
    }

    public boolean isEnglishWikipedia() {
        return wait.until(
                ExpectedConditions.urlContains("en.wikipedia.org")
        );
    }

    public void openArticleLink(String articlePath) {

        By articleLink = By.cssSelector(
                "#mw-content-text a[href$='/" + articlePath + "']"
        );

        wait.until(
                ExpectedConditions.elementToBeClickable(articleLink)
        ).click();
    }
}