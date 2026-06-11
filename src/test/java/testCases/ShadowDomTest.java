package testCases;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.ShadowDomPage;
import utilities.ScreenShotUtils;

public class ShadowDomTest extends BaseTest {

    @Test
    public void verifyShadowDomComponents()
            throws Exception {

        ShadowDomPage shadow =
                new ShadowDomPage(driver);

        shadow.enterText("SDET QA");

        shadow.clickCheckBox();

        shadow.uploadFile(
                "C:\\Users\\masiu\\OneDrive\\Pictures\\20250331.jpg");

        // Blog Link
        shadow.clickBlogLink();

        ScreenShotUtils.captureScreenshot(
                driver,
                "BlogPage");

        System.out.println(
                "Blog Page Title : "
                + shadow.getPageTitle());

        shadow.navigateBack();

        // YouTube Link
        shadow.clickYoutubeLink();

        ScreenShotUtils.captureScreenshot(
                driver,
                "YoutubePage");

        System.out.println(
                "YouTube Page Title : "
                + shadow.getPageTitle());

        shadow.navigateBack();
    }
}