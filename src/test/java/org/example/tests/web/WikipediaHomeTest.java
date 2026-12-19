package org.example.tests.web;

import org.example.core.BaseWebTest;
import org.example.pages.web.EnglishWikipediaPage;
import org.example.pages.web.WikipediaArticlePage;
import org.example.pages.web.WikipediaHomePage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.example.pages.web.WikipediaSearchResultsPage;

public class WikipediaHomeTest extends BaseWebTest {

    @Test(description = "Проверка отображения главной страницы Wikipedia")
    public void shouldDisplayHomePage() {

        WikipediaHomePage homePage = new WikipediaHomePage(driver);

        homePage.open();

        Assert.assertTrue(
                homePage.getTitle().contains("Wikipedia"),
                "Некорректный заголовок страницы"
        );

        Assert.assertTrue(
                homePage.isSearchInputDisplayed(),
                "Поле поиска не отображается"
        );
    }

    @Test(description = "Проверка перехода на англоязычную Wikipedia")
    public void shouldOpenEnglishWikipedia() {

        WikipediaHomePage homePage = new WikipediaHomePage(driver);
        EnglishWikipediaPage englishPage = new EnglishWikipediaPage(driver);

        homePage.open();
        homePage.openEnglishWikipedia();

        Assert.assertTrue(
                englishPage.isOpened(),
                "Англоязычная версия Wikipedia не открылась"
        );

        Assert.assertTrue(
                englishPage.getWelcomeHeading().contains("Welcome to Wikipedia"),
                "Приветственный заголовок отсутствует"
        );
    }

    @DataProvider(name = "articles")
    public Object[][] articles() {
        return new Object[][]{
                {"Java (programming language)"},
                {"Python (programming language)"}
        };
    }

    @Test(
            dataProvider = "articles",
            description = "Проверка поиска статьи по названию"
    )
    public void shouldFindArticle(String articleName) {

        WikipediaHomePage homePage = new WikipediaHomePage(driver);
        WikipediaArticlePage articlePage = new WikipediaArticlePage(driver);

        homePage.open();
        homePage.searchArticle(articleName);

        Assert.assertTrue(
                articlePage.isEnglishWikipedia(),
                "Открылась неправильная языковая версия"
        );

        Assert.assertEquals(
                articlePage.getArticleHeading(),
                articleName,
                "Открылась неправильная статья"
        );
    }

    @Test(description = "Проверка отображения результатов поиска")
    public void shouldDisplaySearchResults() {

        WikipediaHomePage homePage = new WikipediaHomePage(driver);
        WikipediaSearchResultsPage resultsPage =
                new WikipediaSearchResultsPage(driver);

        homePage.open();
        homePage.searchArticle("software testing techniques");

        var results = resultsPage.getResultTexts();

        Assert.assertFalse(
                results.isEmpty(),
                "Результаты поиска отсутствуют"
        );

        Assert.assertTrue(
                results.stream().anyMatch(result ->
                        result.toLowerCase(java.util.Locale.ROOT)
                                .contains("testing")),
                "Результаты не соответствуют поисковому запросу"
        );
    }

    @Test(description = "Проверка перехода по ссылке внутри статьи")
    public void shouldNavigateBetweenArticles() {

        WikipediaHomePage homePage = new WikipediaHomePage(driver);
        WikipediaArticlePage articlePage = new WikipediaArticlePage(driver);

        homePage.open();
        homePage.searchArticle("Java (programming language)");

        Assert.assertEquals(
                articlePage.getArticleHeading(),
                "Java (programming language)",
                "Исходная статья не открылась"
        );

        articlePage.openArticleLink("Java_virtual_machine");

        Assert.assertEquals(
                articlePage.getArticleHeading(),
                "Java virtual machine",
                "Не удалось перейти к связанной статье"
        );
    }
}