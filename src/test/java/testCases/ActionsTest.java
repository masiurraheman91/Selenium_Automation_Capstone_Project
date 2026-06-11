package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.ActionsPage;

public class ActionsTest extends BaseTest {

    @Test
    public void verifyMouseHover() {

        ActionsPage action =
                new ActionsPage(driver);

        action.mouseHover();

        System.out.println(
                "Mouse Hover Successful");
    }

    @Test
    public void verifyDoubleClickCopy() {

        ActionsPage action =
                new ActionsPage(driver);

        String expectedText =
                action.getSourceText();

        action.doubleClickButton();

        String actualText =
                action.getDestinationText();

        Assert.assertEquals(
                actualText,
                expectedText);

        System.out.println(
                "Text copied successfully");
    }

    @Test
    public void verifyDragAndDrop() {

        ActionsPage action =
                new ActionsPage(driver);

        action.dragAndDrop();

        String actualMessage =
                action.getDropMessage();

        Assert.assertEquals(
                actualMessage,
                "Dropped!");

        System.out.println(
                "Drag and Drop Successful");
    }

    @Test
    public void verifySlider() {

        ActionsPage action =
                new ActionsPage(driver);

        action.moveSlider();

        System.out.println(
                "Slider moved successfully");
    }

    @Test
    public void verifyComboBox() {

        ActionsPage action =
                new ActionsPage(driver);

        action.selectItem("Item 25");

        Assert.assertEquals(
                action.getSelectedItem(),
                "Item 25");

        System.out.println(
                "Combo Box Validation Passed - Item 25 selected successfully");
    }

    @Test
    public void verifyStartStopButton() {

        ActionsPage action =
                new ActionsPage(driver);

        action.clickStartStopButton();

        Assert.assertEquals(
                action.getButtonText(),
                "STOP");

        System.out.println(
                "Start button changed to STOP successfully");
    }
}