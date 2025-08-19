package com.utilityPackage;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

import com.basePackage.baseClass;

public class utilityClass extends baseClass{
	
	public static void captureScreenshot(String testName) throws IOException {
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        
        Date date = new Date();
        String stringDate = date.toString().replace(" ", "-").replace(":", "-");
        File dest = new File("./screenshots/" + testName + "_" + stringDate + ".png");

        dest.getParentFile().mkdirs();  // ensures folder exists
        FileHandler.copy(src, dest);

        System.out.println("Screenshot saved: " + dest.getAbsolutePath());
    }

}
