package org.example.tests;

import org.example.base.BaseWebTest;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.junit.jupiter.api.Assertions.*;

public class WikipediaTests extends BaseWebTest {

    @Test
    void tc01_searchMoscow() {
        driver.get(SITE);
        visible(By.id("searchInput")).sendKeys("Москва", Keys.ENTER);
        assertEquals("Москва", visible(By.id("firstHeading")).getText());
        assertTrue(driver.getCurrentUrl().contains("/wiki/"));
    }

    @Test
    void tc02_noResults() {
        driver.get(SITE);
        String query = "zzlipin251671xyz987";
        visible(By.id("searchInput")).sendKeys(query, Keys.ENTER);
        assertTrue(driver.getTitle().contains(query));
        assertEquals("Соответствий запросу не найдено.",
                visible(By.className("mw-search-nonefound")).getText());
    }

    @Test
    void tc03_countryLink() {
        openMoscow();
        visible(By.cssSelector("#mw-content-text a[title='Россия']")).click();
        assertEquals("Россия", visible(By.id("firstHeading")).getText());
    }

    @Test
    void tc04_returnHome() {
        openMoscow();
        visible(By.cssSelector("a.mw-logo")).click();
        assertTrue(visible(By.cssSelector("body.page-Main_Page")).isDisplayed());
        assertTrue(visible(By.id("searchInput")).isEnabled());
    }

    @Test
    void tc05_historySection() {
        openMoscow();
        visible(By.cssSelector("#vector-toc a[href='#История']")).click();
        wait.until(ExpectedConditions.urlContains("#"));
        assertEquals("История", visible(By.cssSelector("h2:target")).getText());
    }

    @Test
    void tc06_referencesSection() {
        openMoscow();
        visible(By.cssSelector("#vector-toc a[href='#Примечания']")).click();
        wait.until(ExpectedConditions.urlContains("#"));
        assertEquals("Примечания", visible(By.cssSelector("h2:target")).getText());
        assertFalse(visible(By.cssSelector("ol.references li")).getText().isBlank());
    }

    @Test
    void tc07_revisionLog() {
        openMoscow();
        visible(By.cssSelector("#ca-history a")).click();
        wait.until(ExpectedConditions.urlContains("action=history"));
        WebElement date = visible(By.cssSelector("#pagehistory .mw-changeslist-date"));
        assertFalse(date.getText().isBlank());
    }

    @Test
    void tc08_discussion() {
        openMoscow();
        visible(By.cssSelector("#ca-talk a")).click();
        assertEquals("Обсуждение:Москва", visible(By.id("firstHeading")).getText());
    }

    @Test
    void tc09_category() {
        openMoscow();
        WebElement category = visible(By.cssSelector("#mw-normal-catlinks li a"));
        String name = category.getText();
        assertFalse(name.isBlank());
        category.click();
        assertEquals("Категория:" + name, visible(By.id("firstHeading")).getText());
    }

    @Test
    void tc10_backToArticle() {
        openMoscow();
        visible(By.cssSelector("#mw-content-text a[title='Россия']")).click();
        assertEquals("Россия", visible(By.id("firstHeading")).getText());
        driver.navigate().back();
        assertEquals("Москва", visible(By.id("firstHeading")).getText());
    }
}
