package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

import utilities.WaitUtils;

public class FormPage {

    WebDriver driver;
    WaitUtils wait;

    public FormPage(WebDriver driver) {

        this.driver = driver;
        wait = new WaitUtils(driver);
    }

	    By txtName = By.id("name");

	    By txtEmail = By.id("email");

	    By txtPhone = By.id("phone");
	    
	    By txtAddress = By.id("textarea");
	    
	    By radioMale = By.id("male");
	    By radioFemale = By.id("female");
	    
	    By countryDropdown = By.id("country");
	    
	    By colorsDropdown = By.id("colors");
	    
	    By animalsDropdown = By.id("animals");
	    
	    
	    
	    By inputField =
	            By.id("input1");

	    By submitButton =
	            By.id("btn1");

	    public void enterName(String name) {

	        driver.findElement(txtName).sendKeys(name);
	    }

	    public void enterEmail(String email) {

	        driver.findElement(txtEmail).sendKeys(email);
	    }

	    public void enterPhone(String phone) {

	        driver.findElement(txtPhone).sendKeys(phone);
	    }
	    public void enterAddress(String address) {

	        driver.findElement(txtAddress).sendKeys(address);
	    }
	    
	    public void selectGender(String gender) {

	        if(gender.equalsIgnoreCase("male")) {
	            driver.findElement(radioMale).click();
	        }
	        else if(gender.equalsIgnoreCase("female")) {
	            driver.findElement(radioFemale).click();
	        }
	    }
	    
	    public void selectDays(String[] days) {

	        for(String day : days) {

	            driver.findElement(By.id(day.toLowerCase())).click();
	        }
	    }
	    
	    public void selectCountry(String country) {

	        Select select =
	                new Select(driver.findElement(countryDropdown));

	        select.selectByVisibleText(country);
	    }
	    
	    
	    public void selectColors(String[] colors) {

	        Select select =
	                new Select(driver.findElement(colorsDropdown));

	        for(String color : colors) {

	            select.selectByVisibleText(color);
	        }
	    }
	    
	    
	    public void selectAnimals(String[] animals) {

	        Select select =
	                new Select(driver.findElement(animalsDropdown));

	        for(String animal : animals) {

	            select.selectByVisibleText(animal);
	        }
	    }
	    
	    
	    
	    public void enterSectionText(
	            String inputId,
	            String text) {

	        wait.waitForElementClickable(
	                By.id(inputId))
	                .sendKeys(text);
	    }

	    public void clickSectionSubmit(
	            String buttonId) {

	        wait.waitForElementClickable(
	                By.id(buttonId))
	                .click();
	    }
	    
	    
	    
	    public void goToPage(String pageNumber) {

	        wait.waitForElementClickable(
	                By.xpath("//ul[@id='pagination']//a[text()='"
	                        + pageNumber + "']"))
	                .click();
	    }
	    
	    public void selectProducts(
	            String[] products) {

	        for(String product : products) {

	            wait.waitForElementClickable(
	                    By.xpath("//td[text()='"
	                            + product
	                            + "']/parent::tr//input[@type='checkbox']"))
	                    .click();

	            System.out.println(
	                    product + " selected successfully");
	        }
	    }
}
