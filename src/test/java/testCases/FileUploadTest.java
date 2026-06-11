package testCases;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.FileUploadPage;

public class FileUploadTest extends BaseTest {

    @Test
    public void verifySingleFileUpload()
            throws InterruptedException {

        FileUploadPage upload =
                new FileUploadPage(driver);

        String filePath =
                "C:\\Users\\masiu\\OneDrive\\Pictures\\Screenshots\\Screenshot 2026-04-29 141956.png";

        upload.uploadSingleFile(filePath);

        Thread.sleep(3000);

        upload.clickUploadButton();

        Thread.sleep(5000);

        System.out.println(
                "Upload button clicked successfully");
    }
    
    
    
    @Test
    public void verifyMultipleFileUpload()
            throws InterruptedException {

        FileUploadPage upload =
                new FileUploadPage(driver);

        String file1 =
                "C:\\Users\\masiu\\OneDrive\\Pictures\\Screenshots\\Screenshot 2026-05-09 142435.png";

        String file2 =
                "C:\\Users\\masiu\\OneDrive\\Pictures\\Screenshots\\Screenshot 2026-05-09 160409.png";

        upload.uploadMultipleFiles(
                file1,
                file2);

        Thread.sleep(3000);

        upload.clickMultipleUploadButton();

        Thread.sleep(5000);

        System.out.println(
                "Multiple Files Uploaded Successfully");
    }
}