package org.example.pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class EnglishWikipediaPage {

    private final WebDriverWait wait;

    private final By welcomeHeading = By.id("mp-welcome");

    public EnglishWikipediaPage(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public boolean isOpened() {
        return wait.until(
                ExpectedConditions.urlContains("en.wikipedia.org")
        );
    }

    public String getWelcomeHeading() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(welcomeHeading)
        ).getText();
    }
}