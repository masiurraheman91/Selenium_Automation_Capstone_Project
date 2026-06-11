package testCases;

import java.util.Set;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HyperLinkPage;
import utilities.ScreenShotUtils;

public class HyperLinkTest extends BaseTest {

    @DataProvider(name = "brokenLinks")
    public Object[][] brokenLinks() {

        return new Object[][] {

            {"Errorcode 400", "Error400Page"},
            {"Errorcode 401", "Error401Page"},
            {"Errorcode 403", "Error403Page"},
            {"Errorcode 404", "Error404Page"},
            {"Errorcode 408", "Error408Page"},
            {"Errorcode 500", "Error500Page"},
            {"Errorcode 502", "Error502Page"},
            {"Errorcode 503", "Error503Page"}
        };
    }

    @Test(dataProvider = "brokenLinks")
    public void verifyBrokenLinks(
            String linkName,
            String screenshotName)
            throws Exception {

        HyperLinkPage link =
                new HyperLinkPage(driver);

        link.clickLink(linkName);

        ScreenShotUtils.captureScreenshot(
                driver,
                screenshotName);

        System.out.println(
                "Page Title : "
                        + link.getPageTitle());

        System.out.println(
                "Current URL : "
                        + link.getCurrentUrl());

        link.navigateBack();
    }

    @DataProvider(name = "laptopLinks")
    public Object[][] laptopLinks() {

        return new Object[][] {

            {"Apple", "ApplePage"},
            {"Lenovo", "LenovoPage"},
            {"Dell", "DellPage"}
        };
    }

    @Test(dataProvider = "laptopLinks")
    public void verifyLaptopLinks(
            String linkName,
            String screenshotName)
            throws Exception {

        HyperLinkPage link =
                new HyperLinkPage(driver);

        link.clickLink(linkName);

        ScreenShotUtils.captureScreenshot(
                driver,
                screenshotName);

        System.out.println(
                "Page Title : "
                + link.getPageTitle());

        System.out.println(
                "Current URL : "
                + link.getCurrentUrl());

        link.navigateBack();
    }

    @DataProvider(name = "wikiData")
    public Object[][] wikiData() {

        return new Object[][] {

            {"Rohit Sharma"},
            {"Virat Kohli"},
            {"MS Dhoni"}
        };
    }

    @Test(dataProvider = "wikiData")
    public void verifyWikipediaSearch(
            String personName)
            throws Exception {

        HyperLinkPage link =
                new HyperLinkPage(driver);

        String parentWindow =
                driver.getWindowHandle();

        link.searchWikipedia(personName);

        wait.waitForWindows(2);

        Set<String> windows =
                driver.getWindowHandles();

        for(String window : windows) {

            if(!window.equals(parentWindow)) {

                driver.switchTo()
                      .window(window);

                break;
            }
        }

        ScreenShotUtils.captureScreenshot(
                driver,
                personName.replace(" ", "_"));

        System.out.println(
                "Wikipedia Page Title : "
                + driver.getTitle());

        driver.close();

        driver.switchTo()
              .window(parentWindow);
    }
}