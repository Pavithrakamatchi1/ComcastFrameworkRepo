package com.comcast.crm.listenerutility;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.comcast.crm.objectrepositoryutility.Baseclass;

public class Listenerimpclass implements ITestListener, ISuiteListener {
	public ExtentSparkReporter spark;
    public static ExtentReports report;
    ExtentTest test;
    
	public void onStart(ISuite suite) {
		System.out.println("Report configuration");
		
		String time=new Date().toString().replace(" ","_").replace(":", "_");
		spark=new ExtentSparkReporter("./AdvancedREport/report_"+time+".html");
		spark.config().setDocumentTitle("CRM Test Suite Results");
		spark.config().setReportName("CRM Report");
		spark.config().setTheme(Theme.DARK);
		
		//add EnV information and create test
		report=new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("OS", "Windows-11");
		report.setSystemInfo("BROWSER", "CHROME-100");

	}

	public void onFinish(ISuite suite) {
		System.out.println("Report backup");
		report.flush();


	}

	public void onTestStart(ITestResult result) {
		System.out.println(result.getMethod().getMethodName() + "START");
		 test=report.createTest(result.getMethod().getMethodName());

	}

	public void onTestSuccess(ITestResult result) {
		System.out.println(result.getMethod().getMethodName() + "END");

	}

	public void onTestFailure(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		String time=new Date().toString().replace(" ","_").replace(":", "_");//it will get the date and time and replace the spaces and colons with underscore

		TakesScreenshot ts = (TakesScreenshot) Baseclass.sdriver;
		String srcfile = ts.getScreenshotAs(OutputType.BASE64);
		test.addScreenCaptureFromBase64String(srcfile,testName+"_"+time);

		//File destfile = new File("./screenshots/" + testName + "+"+time+".png");
	//	try {
			//org.openqa.selenium.io.FileHandler.copy(srcfile, destfile);
		////} catch (IOException e) {
			// TODO Auto-generated catch block
		//	e.printStackTrace();
		//}

	}

	public void onTestSkipped(ITestResult result) {

	}

	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {

	}

}
