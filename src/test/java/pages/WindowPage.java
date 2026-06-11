package pages;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WindowPage {

    WebDriver driver;

    public WindowPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    By newTabButton =
            By.xpath("//button[text()='New Tab']");

    By popupWindowButton =
            By.id("PopUp");

    // New Tab
    public void openNewTab()
            throws InterruptedException {

        String parentWindow =
                driver.getWindowHandle();

        driver.findElement(newTabButton)
              .click();

        new WebDriverWait(driver,
                Duration.ofSeconds(10))
                .until(d ->
                        driver.getWindowHandles().size() > 1);

        Set<String> allWindows =
                driver.getWindowHandles();

        for(String window : allWindows) {

            if(!window.equals(parentWindow)) {

                driver.switchTo()
                      .window(window);

                Thread.sleep(5000); // Observe child tab

                break;
            }
        }

        driver.switchTo()
              .window(parentWindow);
    }

    // Popup Windows
    public void handlePopupWindows()
            throws InterruptedException {

        String parentWindow =
                driver.getWindowHandle();

        driver.findElement(popupWindowButton)
              .click();

        new WebDriverWait(driver,
                Duration.ofSeconds(10))
                .until(d ->
                        driver.getWindowHandles().size() > 2);

        Set<String> allWindows =
                driver.getWindowHandles();

        for(String window : allWindows) {

            if(!window.equals(parentWindow)) {

                driver.switchTo()
                      .window(window);

                Thread.sleep(5000); // Observe popup window

                driver.close();
            }
        }

        driver.switchTo()
              .window(parentWindow);
    }
}