package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.comcast.crm.generic.Fileutility.ExcelUtility;
import com.comcast.crm.generic.Fileutility.Fileutility;
import com.comcast.crm.generic.databaseutility.DatabaseUtility;
import com.comcast.crm.generic.webdriverutility.Javautility;

public class Baseclass {
	public DatabaseUtility dbLib = new DatabaseUtility();
	public Fileutility fLib = new Fileutility();
	public ExcelUtility eLib = new ExcelUtility();
	public Javautility jLib = new Javautility();
	public static WebDriver sdriver;
	public static WebDriver driver;
	public ExtentSparkReporter spark;
	public ExtentTest test;
	public ExtentReports report;

	@BeforeSuite
	public void configBS() {
		System.out.println("Connect to DB,Report config");
		dbLib.getDbconnection();
		spark = new ExtentSparkReporter("./AdvancedREport/report.html");
		spark.config().setDocumentTitle("CRM Test Suite Results");
		spark.config().setReportName("CRM Report");
		spark.config().setTheme(Theme.DARK);

		// add EnV information and create test
		report = new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("OS", "Windows-11");
		report.setSystemInfo("BROWSER", "CHROME-100");
	}

	@BeforeClass
	public void configBC() throws Throwable {
		System.out.println("Launch the browser");
		String BROWSER = fLib.getDatafrompropertiesfile("browser");
		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equals("edge")) {
			driver = new EdgeDriver();
		} else if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
		} else {
			driver = new ChromeDriver();
		}
		sdriver = driver;

		String URL = fLib.getDatafrompropertiesfile("url");
		driver.get(URL);
		driver.manage().window().maximize();

		Login lp = new Login(driver);
		lp.loginToapp(URL);

	}

	@BeforeMethod
	public void configBM() throws Throwable {
		driver.manage().window().maximize();
		System.out.println("login");
		String EMAIL = fLib.getDatafrompropertiesfile("email");
		String PASSWORD = fLib.getDatafrompropertiesfile("password");

		Credentialspage crp = new Credentialspage(driver);
		crp.navigatetologinToapp(EMAIL, PASSWORD);
		Thread.sleep(3000);

	}

	@AfterMethod
	public void configAM() throws Throwable {
		System.out.println("logout");
		Home hp = new Home(driver);
		hp.logout();
	}

	@AfterClass
	public void configAC() throws Throwable {
		System.out.println("close the browser");
		driver.quit();
	}

	@AfterSuite
	public void configAS() throws Throwable {
		System.out.println("close DB,Report backup");
		dbLib.closeDbconnection();
		report.flush();

	}
}
