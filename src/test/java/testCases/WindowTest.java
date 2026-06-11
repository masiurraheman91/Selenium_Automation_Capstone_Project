package testCases;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.WindowPage;

public class WindowTest extends BaseTest {

    @Test
    public void verifyNewTab()
            throws InterruptedException {

        WindowPage window =
                new WindowPage(driver);

        window.openNewTab();
    }

    @Test
    public void verifyPopupWindows()
            throws InterruptedException {

        WindowPage window =
                new WindowPage(driver);

        window.handlePopupWindows();
    }
}