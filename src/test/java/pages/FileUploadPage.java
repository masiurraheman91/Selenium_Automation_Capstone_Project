package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FileUploadPage {

    WebDriver driver;

    public FileUploadPage(WebDriver driver) {

        this.driver = driver;
    }

    // Locators
    By singleFileUpload = By.id("singleFileInput");

    By uploadSingleFileButton =
            By.xpath("//button[text()='Upload Single File']");
    
    By multipleFileUpload =
            By.id("multipleFilesInput");

    By uploadMultipleFilesButton =
            By.xpath("//button[text()='Upload Multiple Files']");

    // Methods
    public void uploadSingleFile(String filePath) {

        driver.findElement(singleFileUpload)
              .sendKeys(filePath);

        System.out.println(
                "Selected File : "
                + driver.findElement(singleFileUpload)
                        .getAttribute("value"));
    }

    public void clickUploadButton() {

        driver.findElement(uploadSingleFileButton)
              .click();
    }
    
    
    
    
    public void uploadMultipleFiles(
            String file1,
            String file2) {

        driver.findElement(multipleFileUpload)
              .sendKeys(file1 + "\n" + file2);
    }

    public void clickMultipleUploadButton() {

        driver.findElement(uploadMultipleFilesButton)
              .click();
    }
}