package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class DatePicker {
	WebDriver driver;

    public DatePicker(WebDriver driver) {

        this.driver = driver;
    }

    By datePicker = By.id("datepicker");
    
    //second date picker
    By secondDatePicker = By.id("txtDate");

    By monthDropdown = By.className("ui-datepicker-month");

    By yearDropdown = By.className("ui-datepicker-year");
    
    By submitButton =
            By.xpath("//button[text()='Submit']");
    
    
    
    //third date picker
    By startDate = By.id("start-date");

    By endDate = By.id("end-date");
    

    public void selectDate(String date) {

        driver.findElement(datePicker).sendKeys(date);
    }
    
    
    public void selectSecondDate(
            String day,
            String month,
            String year) {

        driver.findElement(secondDatePicker).click();

        Select monthSelect =
                new Select(driver.findElement(monthDropdown));

        monthSelect.selectByVisibleText(month);

        Select yearSelect =
                new Select(driver.findElement(yearDropdown));

        yearSelect.selectByVisibleText(year);

        driver.findElement(
                By.xpath("//a[text()='" + day + "']"))
                .click();
        
        
        
       
    }
    
    
    public void selectStartDate(String date) {

        driver.findElement(startDate).sendKeys(date);
    }
    public void selectEndDate(String date) {

        driver.findElement(endDate).sendKeys(date);
    }
    
    public void clickSubmit() {

        driver.findElement(submitButton).click();
    }

}
