package org.example.pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WikipediaHomePage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By searchInput = By.id("searchInput");
    private final By searchButton = By.cssSelector("button[type='submit']");
    private final By englishLink = By.id("js-link-box-en");

    public WikipediaHomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void open() {
        driver.get(System.getProperty(
                "baseUrl", "https://www.wikipedia.org/"
        ));
    }

    public String getTitle() {
        return driver.getTitle();
    }

    public boolean isSearchInputDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(searchInput)
        ).isDisplayed();
    }

    public void openEnglishWikipedia() {
        wait.until(
                ExpectedConditions.elementToBeClickable(englishLink)
        ).click();
    }

    public void searchArticle(String query) {
        WebElement input = wait.until(
                ExpectedConditions.elementToBeClickable(searchInput)
        );

        input.clear();
        input.sendKeys(query);

        wait.until(
                ExpectedConditions.elementToBeClickable(searchButton)
        ).click();
    }
}