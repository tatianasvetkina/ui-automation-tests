package org.example.tests.mobile;

import org.example.core.BaseMobileTest;
import org.example.pages.mobile.WikipediaMobileArticlePage;
import org.example.pages.mobile.WikipediaMobileHomePage;
import org.example.pages.mobile.WikipediaMobileSearchPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WikipediaMobileTest extends BaseMobileTest {

    private static final String ARTICLE =
            "Java (programming language)";

    @Test(description = "Проверка отображения главного экрана")
    public void shouldDisplayHomeScreen() {

        WikipediaMobileHomePage homePage =
                new WikipediaMobileHomePage(driver);

        Assert.assertTrue(
                homePage.isHomeDisplayed(),
                "Главный экран не отображается"
        );

        Assert.assertTrue(
                homePage.isSearchDisplayed(),
                "Вкладка поиска не отображается"
        );
    }

    @Test(description = "Проверка результатов поиска")
    public void shouldFindArticles() {

        WikipediaMobileHomePage homePage =
                new WikipediaMobileHomePage(driver);

        WikipediaMobileSearchPage searchPage =
                new WikipediaMobileSearchPage(driver);

        homePage.openSearch();
        searchPage.search("Java");

        Assert.assertTrue(
                searchPage.isResultDisplayed(ARTICLE),
                "Статья Java не найдена"
        );

        Assert.assertTrue(
                searchPage.isResultDisplayed("JavaScript"),
                "Статья JavaScript не найдена"
        );
    }

    @Test(description = "Проверка открытия статьи и её заголовка")
    public void shouldOpenArticle() {

        WikipediaMobileArticlePage articlePage = openJavaArticle();

        Assert.assertTrue(
                articlePage.isArticleTitleDisplayed(ARTICLE),
                "Заголовок открытой статьи не соответствует ожидаемому"
        );
    }

    @Test(description = "Проверка открытия оглавления статьи")
    public void shouldDisplayArticleContents() {

        WikipediaMobileArticlePage articlePage = openJavaArticle();

        Assert.assertTrue(
                articlePage.isArticleTitleDisplayed(ARTICLE),
                "Статья не открылась"
        );

        articlePage.openContents();

        Assert.assertTrue(
                articlePage.isContentsSectionDisplayed("History"),
                "Раздел History отсутствует в оглавлении"
        );
    }

    private WikipediaMobileArticlePage openJavaArticle() {

        WikipediaMobileHomePage homePage =
                new WikipediaMobileHomePage(driver);

        WikipediaMobileSearchPage searchPage =
                new WikipediaMobileSearchPage(driver);

        homePage.openSearch();
        searchPage.search("Java");
        searchPage.openResult(ARTICLE);

        return new WikipediaMobileArticlePage(driver);
    }
}