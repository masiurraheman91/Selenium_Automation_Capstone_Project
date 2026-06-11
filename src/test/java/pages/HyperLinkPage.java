package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utilities.WaitUtils;

public class HyperLinkPage {

    WebDriver driver;
    WaitUtils wait;

    public HyperLinkPage(WebDriver driver) {

        this.driver = driver;
        wait = new WaitUtils(driver);
    }

    By wikiSearchBox =
            By.id("Wikipedia1_wikipedia-search-input");

    By wikiSearchButton =
            By.className("wikipedia-search-button");

    public void clickLink(String linkText) {

        wait.waitForElementClickable(
                By.linkText(linkText))
                .click();
    }

    public String getPageTitle() {

        return driver.getTitle();
    }

    public String getCurrentUrl() {

        return driver.getCurrentUrl();
    }

    public void navigateBack() {

        driver.navigate().back();
    }

    public void searchWikipedia(String personName) {

        wait.waitForElementClickable(
                wikiSearchBox)
                .clear();

        wait.waitForElementClickable(
                wikiSearchBox)
                .sendKeys(personName);

        wait.waitForElementClickable(
                wikiSearchButton)
                .click();

        wait.waitForElementClickable(
                By.partialLinkText(personName))
                .click();
    }
}