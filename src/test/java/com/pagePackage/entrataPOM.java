package com.pagePackage;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import com.basePackage.baseClass;

public class entrataPOM extends baseClass {
	 @FindBy(xpath="(//a[text()='Sign in'])[2]") public WebElement signIn;
	    @FindBy(xpath="//a[text()='Watch demo']") public WebElement watchDemo;
	    @FindBy(xpath="//div[text()='Products']") public WebElement products;
	    @FindBy(xpath="//div[@class='dropdown_link-heading']") public List<WebElement> resources;
	    @FindBy(xpath="(//div[text()='Solutions'])[1]") public WebElement solutions;
	    @FindBy(xpath="//div[@class='dropdown_link-content']") public List<WebElement> solContents;
	    @FindBy(xpath="//a[text()='Careers']") public WebElement careers;
	    @FindBy(tagName="h1") public WebElement header;

	    public entrataPOM(){
	        PageFactory.initElements(driver, this);
	    }

	    // Actions
	    public String getPageTitle() {
	        return driver.getTitle();
	    }

	    public String getHeaderText() {
	        return header.getText();
	    }

	    public void clickSignIn() {
	        signIn.click();
	    }

	    public void clickWatchDemo() {
	        watchDemo.click();
	    }

	    public List<WebElement> getProductsDropdown() {
	        act.moveToElement(products).build().perform();
	        return resources;
	    }

	    public List<WebElement> getSolutionsDropdown() {
	        act.moveToElement(solutions).build().perform();
	        return solContents;
	    }

	    public void clickCareers() {
	        wait.until(ExpectedConditions.visibilityOf(careers));
	        careers.click();
	       
	    }
}
