package pages;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AlertPage {

    WebDriver driver;

    public AlertPage(WebDriver driver) {

        this.driver = driver;
    }

    By simpleAlertButton = By.id("alertBtn");

    By confirmationAlertButton = By.id("confirmBtn");

    By promptAlertButton = By.id("promptBtn");

    public void handleSimpleAlert()
            throws InterruptedException {

        driver.findElement(simpleAlertButton)
              .click();

        Alert alert =
                new WebDriverWait(driver,
                        Duration.ofSeconds(10))
                        .until(ExpectedConditions
                                .alertIsPresent());

        System.out.println(alert.getText());

        Thread.sleep(3000); // Observation

        alert.accept();
    }

    public void handleConfirmationAlert(
            String action)
            throws InterruptedException {

        driver.findElement(
                confirmationAlertButton)
                .click();

        Alert alert =
                new WebDriverWait(driver,
                        Duration.ofSeconds(10))
                        .until(ExpectedConditions
                                .alertIsPresent());

        System.out.println(alert.getText());

        Thread.sleep(3000); // Observation

        if(action.equalsIgnoreCase("accept")) {

            alert.accept();

        } else {

            alert.dismiss();
        }
    }

    public void handlePromptAlert(
            String text)
            throws InterruptedException {

        driver.findElement(promptAlertButton)
              .click();

        Alert alert =
                new WebDriverWait(driver,
                        Duration.ofSeconds(10))
                        .until(ExpectedConditions
                                .alertIsPresent());

        System.out.println(alert.getText());

        Thread.sleep(3000); // Observation

        alert.sendKeys(text);

        Thread.sleep(2000); // Observation

        alert.accept();
    }
}