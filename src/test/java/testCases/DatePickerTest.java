package testCases;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.DatePicker;

public class DatePickerTest extends BaseTest {

    @Test
    public void verifyDatePicker() throws InterruptedException {

        DatePicker date =
                new DatePicker(driver);

        date.selectDate("06/06/2026");
        
        driver.findElement(By.tagName("body")).click();
        
        DatePicker date2 =
                new DatePicker(driver);

        date2.selectSecondDate(
                "21",
                "Jun",
                "2026");
        
        
        
        date.selectStartDate("20-06-2026");

        date.selectEndDate("30-06-2026");
        
        
        date.clickSubmit();
        
        Thread.sleep(3000);
    }

    
    
    
   
}

