package org.example.pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class WikipediaSearchResultsPage {

    private final WebDriverWait wait;

    private final By searchResults = By.cssSelector("li.mw-search-result");

    public WikipediaSearchResultsPage(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public List<String> getResultTexts() {
        return wait.until(
                        ExpectedConditions.visibilityOfAllElementsLocatedBy(searchResults)
                ).stream()
                .map(WebElement::getText)
                .toList();
    }
}