package testCases;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.FormPage;

public class FormTest extends BaseTest {
	  @Test
	    public void verifyFormFields() throws InterruptedException {

	        FormPage form = new FormPage(driver);

	        form.enterName("Masiur");

	        form.enterEmail("masiur@gmail.com");

	        form.enterPhone("000000000000");
	        
	        form.enterAddress("Bhubaneswar, Odisha");
	        
	        form.selectGender("male");
	        
	        String[] selectedDays = {"monday","wednesday","friday"};

	        form.selectDays(selectedDays);
	        
	        form.selectCountry("India");
	        
	        
	        String[] selectedColors = {"Red","Blue","Green"};
	        form.selectColors(selectedColors);
	        
	        
	        
	        String[] animals = {"Cat","Dog","Lion"};
	        form.selectAnimals(animals);
	        
	        Thread.sleep(3000);

}
	@Test
	public void verifySectionForms() {

	    FormPage form =
	            new FormPage(driver);

	    form.enterSectionText(
	            "input1",
	            "Section 1 Data");

	    form.clickSectionSubmit(
	            "btn1");

	    form.enterSectionText(
	            "input2",
	            "Section 2 Data");

	    form.clickSectionSubmit(
	            "btn2");

	    form.enterSectionText(
	            "input3",
	            "Section 3 Data");

	    form.clickSectionSubmit(
	            "btn3");

	    System.out.println(
	            "All section forms executed successfully");
	}
	
	@Test
	public void verifyPaginationTable() throws InterruptedException {

	    FormPage form =
	            new FormPage(driver);

	    form.goToPage("3");

	    String[] products = {

	            "Smart Home Hub",
	            "Router",
	            "Portable Charger"
	    };
	    Thread.sleep(3000);

	    form.selectProducts(products);
	}	  
}

