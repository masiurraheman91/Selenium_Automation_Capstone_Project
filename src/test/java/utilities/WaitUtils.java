package utilities;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtils {

    WebDriver driver;
    WebDriverWait wait;

    public WaitUtils(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10));
    }

    public WebElement waitForElementVisible(By locator) {

        return wait.until(
                ExpectedConditions
                .visibilityOfElementLocated(locator));
    }

    public WebElement waitForElementClickable(By locator) {

        return wait.until(
                ExpectedConditions
                .elementToBeClickable(locator));
    }

    public boolean waitForAlert() {

        return wait.until(
                ExpectedConditions.alertIsPresent())
                != null;
    }

    public boolean waitForWindows(int numberOfWindows) {

        return wait.until(
                ExpectedConditions
                .numberOfWindowsToBe(numberOfWindows));
    }
    public boolean waitForTitleContains(
            String title) {

        return wait.until(
                ExpectedConditions
                .titleContains(title));
    }
}
