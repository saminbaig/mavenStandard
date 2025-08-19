package com.testPackage;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentListner implements ITestListener{
	ExtentSparkReporter htmlReporter;
	ExtentReports reports;
	ExtentTest test;
	public void cofigureReport() {
		htmlReporter=new ExtentSparkReporter("ExtentListnerReport.html");
		reports=new ExtentReports();
		//attach this reports obj with ExtentSparkReporter
		reports.attachReporter(htmlReporter);
		
		//add system/environment info
		reports.setSystemInfo("Machine:", "TestPC1");
		reports.setSystemInfo("OS:", "Window11");
		reports.setSystemInfo("Browser", "Chrome");
		reports.setSystemInfo("Host:", "QA");
		reports.setSystemInfo("User Name", "Sameen Baig");
		
		//configuration to change look and feel of the report
		htmlReporter.config().setDocumentTitle("Extent Listner Report Demo");
		htmlReporter.config().setReportName("This is my first Report");
		htmlReporter.config().setTheme(Theme.DARK);
	}
	
	//call one time only before test execution of the class
	public void onStart(ITestContext Result) {
		cofigureReport(); //call configure() report in onStart method
		System.out.println("On Start method invokes...");
	}
	
	//when test case get started, this method is called before every method
	public void onTestStart(ITestResult Result) {
		System.out.println("Name of the test method started:"+Result.getName());
		
	}
	
	//when test case get failed, this method is called.
	public void onTestFailure(ITestResult Result) {
		System.out.println("Name of the test method failed:"+Result.getName());
		test=reports.createTest(Result.getName());
		test.log(Status.FAIL,MarkupHelper.createLabel("Name of the failed TC is: "+Result.getName(),ExtentColor.RED));
     }
	
	//when test case successfully passed, this method is called.
		public void onTestSuccess(ITestResult Result) {
			System.out.println("Name of the test method successfully passed:"+Result.getName());
			test=reports.createTest(Result.getName());
			test.log(Status.PASS,MarkupHelper.createLabel("Name of the passed TC is: "+Result.getName(),ExtentColor.GREEN));
	     }
		
		//when test case get skipped, this method is called.
		public void onTestSkipped(ITestResult Result) {
			System.out.println("Name of the test method skipped:"+Result.getName());
			test=reports.createTest(Result.getName());
			test.log(Status.SKIP,MarkupHelper.createLabel("Name of the SKIPPED TC is: "+Result.getName(),ExtentColor.GREY));
	     }
		
		//only provide body to this method
		public void onTestFailedButWithinSuccessPercentage(ITestResult Result) {
			
		}
		//call one time only after execution of the class
		public void onFinish(ITestContext Result) {
			System.out.println("onFinished method invoked...");
			reports.flush(); //very important method after operation
			
		}


}
