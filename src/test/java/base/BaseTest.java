package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;
import utilities.ConfigReader;
import utilities.WaitUtils;

public class BaseTest {

    protected WebDriver driver;

    protected ConfigReader config;

    protected WaitUtils wait;

    @BeforeMethod
    public void setup() {

        config = new ConfigReader();

        WebDriverManager.chromedriver().setup();

        driver = new ChromeDriver();

        wait = new WaitUtils(driver);

        driver.manage().window().maximize();

        driver.manage().timeouts()
              .pageLoadTimeout(Duration.ofSeconds(30));

        driver.get(config.getProperty("url"));
    }

    @AfterMethod
    public void tearDown() {

        if(driver != null) {

            driver.quit();
        }
    }
}