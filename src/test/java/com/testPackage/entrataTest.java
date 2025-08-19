package com.testPackage;

import java.io.IOException;

import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.basePackage.baseClass;
import com.pagePackage.entrataPOM;
import com.utilityPackage.utilityClass;

public class entrataTest extends baseClass {
	 entrataPOM ent;

	    @BeforeClass
	    public void setup() throws IOException {
	    	super.setup(); // from baseClass
	        ent = new entrataPOM();
	    }

	    @Test(priority=1)
	    public void verifyTitleTest() {
	        String title = ent.getPageTitle();
	        Assert.assertTrue(title.contains("Entrata"), "Page title mismatch");
	    }

	    @Test(priority=2)
	    public void verifyHeaderTest() {
	        String headerText = ent.getHeaderText();
	        Assert.assertEquals(headerText, "Introducing Homebody RXP2", "Header mismatch");
	    }

	    @Test(priority=3)
	    public void signInTest() {
	        Assert.assertTrue(ent.signIn.isEnabled(), "Sign in button disabled");
	        ent.clickSignIn();
	    }

	    @Test(priority=4)
	    public void watchDemoTest() {
	        Assert.assertTrue(ent.watchDemo.isEnabled(), "Watch Demo button disabled");
	        ent.clickWatchDemo();
	    }

	    @Test(priority=5)
	    public void productsDropdownTest() {
	        Assert.assertTrue(ent.getProductsDropdown().size() > 1, "Products dropdown should have items");
	    }

	    @Test(priority=6)
	    public void solutionsDropdownTest() {
	        Assert.assertTrue(ent.getSolutionsDropdown().size() > 0, "Solutions dropdown should have items");
	    }

	    @Test(priority=7)
	    public void careersTest() {
	        ent.clickCareers();
	        Assert.assertTrue(driver.getTitle().contains("Careers"), "Careers page not opened");
	    }

	    @AfterMethod
	    public void captureFailure(ITestResult result) throws IOException {
	        if (result.getStatus() == ITestResult.FAILURE) {
	            utilityClass.captureScreenshot(result.getName());
	        }
	    }

//	    @AfterClass
//	    public void tearDown() {
//	        driver.quit();
//	    }
	

}
