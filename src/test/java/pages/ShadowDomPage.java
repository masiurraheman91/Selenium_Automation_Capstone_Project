package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import utilities.WaitUtils;

public class ShadowDomPage {

    WebDriver driver;
    WaitUtils wait;

    By shadowHostLocator =
            By.id("shadow_host");

    By youtubeLink =
            By.linkText("Youtube");

    public ShadowDomPage(WebDriver driver) {

        this.driver = driver;
        wait = new WaitUtils(driver);
    }

    public void enterText(String text) {

        WebElement shadowHost =
                wait.waitForElementVisible(
                        shadowHostLocator);

        SearchContext shadowRoot =
                shadowHost.getShadowRoot();

        WebElement inputBox =
                shadowRoot.findElement(
                        By.cssSelector(
                                "input[type='text']"));

        ((JavascriptExecutor) driver)
                .executeScript(
                        "arguments[0].scrollIntoView({block:'center'});",
                        inputBox);

        inputBox.sendKeys(text);
    }

    public void clickCheckBox() {

        WebElement shadowHost =
                wait.waitForElementVisible(
                        shadowHostLocator);

        SearchContext shadowRoot =
                shadowHost.getShadowRoot();

        WebElement checkbox =
                shadowRoot.findElement(
                        By.cssSelector(
                                "input[type='checkbox']"));

        if (!checkbox.isSelected()) {

            checkbox.click();
        }
    }

    public void uploadFile(String filePath) {

        WebElement shadowHost =
                wait.waitForElementVisible(
                        shadowHostLocator);

        SearchContext shadowRoot =
                shadowHost.getShadowRoot();

        WebElement fileUpload =
                shadowRoot.findElement(
                        By.cssSelector(
                                "input[type='file']"));

        fileUpload.sendKeys(filePath);
    }

    public void clickBlogLink() {

        WebElement shadowHost =
                wait.waitForElementVisible(
                        shadowHostLocator);

        SearchContext shadowRoot =
                shadowHost.getShadowRoot();

        WebElement blogLink =
                shadowRoot.findElement(
                        By.linkText("Blog"));

        ((JavascriptExecutor) driver)
                .executeScript(
                        "arguments[0].click();",
                        blogLink);
    }

    public void clickYoutubeLink() {

        wait.waitForElementClickable(
                youtubeLink)
                .click();
    }

    public String getPageTitle() {

        return driver.getTitle();
    }

    public void navigateBack() {

        driver.navigate().back();
    }
}