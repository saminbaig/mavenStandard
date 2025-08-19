package com.testPackage;

import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebElement;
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
	 Logger log = LogManager.getLogger(entrataTest.class);

	    @BeforeClass
	    public void setup() throws IOException {
	    	super.setup(); // from baseClass
	        ent = new entrataPOM();
	        log.info("Browser launched and Entrata page opened.");
	    }

	    @Test(priority=1)
	    public void verifyTitleTest() {
	        String title = ent.getPageTitle();
	        Assert.assertTrue(title.contains("Entrata"), "Page title mismatch");
	        log.info("Page title verified successfully.");
	    }

	    @Test(priority=2)
	    public void verifyHeaderTest() {
	        String headerText = ent.getHeaderText();
	        Assert.assertEquals(headerText, "Introducing Homebody RXP2", "Header mismatch");
	        log.info("Header verified successfully.");
	    }

	    @Test(priority=3)
	    public void signInTest() {
	        Assert.assertTrue(ent.signIn.isEnabled(), "Sign in button disabled");
	        log.info("Sign in button is enabled.");
	        ent.clickSignIn();
	        log.info("Clicked on Sign In button.");
	        
	    }

	    @Test(priority=4)
	    public void watchDemoTest() {
	        Assert.assertTrue(ent.watchDemo.isEnabled(), "Watch Demo button disabled");
	        log.info("Watch Demo button is enabled.");
	        ent.clickWatchDemo();
	        log.info("Clicked on Watch Demo button.");
	        
	    }

	    @Test(priority=5)
	    public void productsDropdownTest() {
	        Assert.assertTrue(ent.getProductsDropdown().size() > 1, "Products dropdown should have items");
	        log.info("Products dropdown items count: " + ent.getProductsDropdown().size());
	        for(WebElement prods:ent.getProductsDropdown()) {
	        	//System.out.println(prods.getText());
	        	log.info("Product link: " + prods.getText()); // ✅ better than System.out
	        }
	    }

	    @Test(priority=6)
	    public void solutionsDropdownTest() {
	        Assert.assertTrue(ent.getSolutionsDropdown().size() > 0, "Solutions dropdown should have items");
	        log.info("Solutions dropdown items count: " + ent.getSolutionsDropdown().size());
	    }

	    @Test(priority=7)
	    public void careersTest() {
	        ent.clickCareers();
	        log.info("Clicked on Careers link.");
	        Assert.assertTrue(driver.getTitle().contains("Careers"), "Careers page not opened");
	        log.info("Careers page opened successfully.");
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
