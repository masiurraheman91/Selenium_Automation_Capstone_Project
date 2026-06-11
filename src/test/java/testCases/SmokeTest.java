package testCases;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;

public class SmokeTest extends BaseTest {
	  @Test
	    public void verifyWebsiteTitle() {

	        String actualTitle = driver.getTitle();

	        System.out.println(actualTitle);

	        Assert.assertFalse(actualTitle.isEmpty(),
	                "Title should not be empty");
	    }

}
