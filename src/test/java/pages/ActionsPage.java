package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class ActionsPage {

    WebDriver driver;

    public ActionsPage(WebDriver driver) {

        this.driver = driver;
    }

    By mouseHoverButton =
            By.className("dropbtn");

    By doubleClickButton =
            By.xpath("//button[text()='Copy Text']");

    By dragSource =
            By.id("draggable");

    By dropTarget =
            By.id("droppable");

    By sliderHandles =
            By.className("ui-slider-handle");

    By sourceTextBox =
            By.id("field1");

    By destinationTextBox =
            By.id("field2");

    By comboBox =
            By.id("comboBox");

    By startStopButton =
            By.xpath("//button[contains(@onclick,'toggleButton')]");

    public void mouseHover() {

        Actions actions =
                new Actions(driver);

        actions.moveToElement(
                driver.findElement(mouseHoverButton))
                .perform();
    }

    public void doubleClickButton() {

        Actions actions =
                new Actions(driver);

        actions.doubleClick(
                driver.findElement(doubleClickButton))
                .perform();
    }

    public String getSourceText() {

        return driver.findElement(sourceTextBox)
                     .getAttribute("value");
    }

    public String getDestinationText() {

        return driver.findElement(destinationTextBox)
                     .getAttribute("value");
    }

    public void dragAndDrop() {

        Actions actions =
                new Actions(driver);

        actions.dragAndDrop(
                driver.findElement(dragSource),
                driver.findElement(dropTarget))
                .perform();
    }

    public String getDropMessage() {

        return driver.findElement(dropTarget)
                     .getText();
    }

    public void moveSlider() {

        Actions actions =
                new Actions(driver);

        List<WebElement> handles =
                driver.findElements(sliderHandles);

        WebElement leftHandle =
                handles.get(0);

        WebElement rightHandle =
                handles.get(1);

        actions.dragAndDropBy(
                leftHandle,
                50,
                0)
                .perform();

        actions.dragAndDropBy(
                rightHandle,
                -50,
                0)
                .perform();
    }

    public void selectItem(String item) {

        driver.findElement(comboBox)
              .click();

        driver.findElement(
                By.xpath("//div[@class='option' and text()='"
                        + item + "']"))
                .click();
    }

    public String getSelectedItem() {

        return driver.findElement(comboBox)
                     .getAttribute("value");
    }

    public void clickStartStopButton() {

        driver.findElement(startStopButton)
              .click();
    }

    public String getButtonText() {

        return driver.findElement(startStopButton)
                     .getText();
    }
}