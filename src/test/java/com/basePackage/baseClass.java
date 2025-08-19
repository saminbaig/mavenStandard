package com.basePackage;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;

import io.github.bonigarcia.wdm.WebDriverManager;

public class baseClass {
	
	public static Properties prop;
	public static WebDriver driver=null;
	public static Actions act;
	public static FileReader propFileReader;
	public static ChromeOptions option;
	public static WebDriverWait wait;
  
    @BeforeTest
	public void setup() throws IOException {
		System.out.println("Before Test");
		System.out.println("Setup Method");
		option=new ChromeOptions();
		option.addArguments("--disable-notifications");
		
		if (driver==null){
			prop=new Properties();
			propFileReader = new FileReader("C:\\Users\\Netizens\\eclipse-workspace\\com.mavenPr4\\configurationFiles\\config.properties");
			prop.load(propFileReader);
			System.out.println("FileReader");
		}

		if (prop.getProperty("Browser").equalsIgnoreCase("Chrome")) {
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver(option);

		}
		else if (prop.getProperty("Browser").equalsIgnoreCase("Edge")) {
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
			driver.get(prop.getProperty("Url"));
		}
		
		act= new Actions(driver);
		driver.manage().window().maximize();
		driver.get(prop.getProperty("Url"));
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		
		System.out.println("Browser Launched and Url is entered.");
	}

}
