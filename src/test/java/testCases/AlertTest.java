package testCases;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.AlertPage;

public class AlertTest extends BaseTest {

    @Test
    public void verifySimpleAlert()
            throws InterruptedException {

        AlertPage alert =
                new AlertPage(driver);

        alert.handleSimpleAlert();

        alert.handleConfirmationAlert(
                "accept");

        alert.handlePromptAlert(
                "Welcome to SDET");
    }
}