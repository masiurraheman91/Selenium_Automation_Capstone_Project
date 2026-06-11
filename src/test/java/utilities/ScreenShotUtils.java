package utilities;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenShotUtils {

    public static void captureScreenshot(
            WebDriver driver,
            String screenshotName)
            throws IOException {

        File source =
                ((TakesScreenshot) driver)
                .getScreenshotAs(OutputType.FILE);

        File destination =
                new File("./screenshots/"
                        + screenshotName
                        + ".png");

        destination.getParentFile().mkdirs();

        Files.copy(
                source.toPath(),
                destination.toPath(),
                StandardCopyOption.REPLACE_EXISTING);

        System.out.println(
                "Screenshot saved at: "
                + destination.getAbsolutePath());
    }
}