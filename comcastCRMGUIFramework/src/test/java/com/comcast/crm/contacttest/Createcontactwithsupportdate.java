package com.comcast.crm.contacttest;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.comcast.crm.generic.Fileutility.ExcelUtility;
import com.comcast.crm.generic.Fileutility.Fileutility;
import com.comcast.crm.generic.webdriverutility.Javautility;

public class Createcontactwithsupportdate {

	public static void main(String[] args) throws Throwable {

		//read common data from property file
		Fileutility fLib=new Fileutility(); //creating object
		ExcelUtility eLib=new ExcelUtility(); 
		Javautility jLib=new Javautility();
				
				String URL=fLib.getDatafrompropertiesfile("url");
		        String BROWSER=fLib.getDatafrompropertiesfile("browser");
				String EMAIL=fLib.getDatafrompropertiesfile("email");
				String PASSWORD=fLib.getDatafrompropertiesfile("password");
				
				//generate the random number
				//Random random=new Random();
				//int randomInt=random.nextInt(1000);//setting max limit
				
				//Read Testscript data from Excel sheet
				
				//FileInputStream fis1=new FileInputStream("./testdata/testScriptdata.xlsx");
						//Workbook wb=WorkbookFactory.create(fis1);
						//Sheet sh=wb.getSheet("org");
						//Row row=sh.getRow(10);
						//String Lastname=row.getCell(2).toString();
						//wb.close();
				String Lastname=eLib.getDatafromexcel("org", 10, 2)+jLib.getRandomnumber();
				
						WebDriver driver=null;
						if(BROWSER.equals("chrome")) {
							driver=new ChromeDriver();
						}else if(BROWSER.equals("edge")) {
							driver=new EdgeDriver();
						}else if(BROWSER.equals("firefox")) {
							driver=new FirefoxDriver();
						}else 
							driver=new ChromeDriver();
						
						//step1:login
					driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
					driver.get(URL);
					Thread.sleep(3000);
					driver.manage().window().maximize();
					driver.findElement(By.className("custom-login")).click();;
					
					driver.findElement(By.name("username")).sendKeys(EMAIL);
					driver.findElement(By.name("password")).sendKeys(PASSWORD);
					driver.findElement(By.xpath("//button[@type='submit']")).click();
					
					//Date dateobj=new Date();

					//SimpleDateFormat sim=new SimpleDateFormat("yyyy-MM-dd");
					//String StartDate=sim.format(dateobj);
					
					//Calendar cal=sim.getCalendar();
					//cal.add(Calendar.DAY_OF_MONTH, 30);//it will add 30 days to the current date
					//String endDate=sim.format(cal.getTime());
					String StartDate=jLib.getSystemdateYYYYMMDD();
					String endDate=jLib.getRequiredDateYYYYDDMM(30);
					
					driver.findElement(By.xpath("//a[text()='Add custom fields']")).click();
					driver.findElement(By.xpath("(//i[@title='Edit'])[49]")).click();
					driver.findElement(By.name("fieldLabel")).sendKeys(StartDate);//start date
					driver.findElement(By.name("saveButton")).click();
					
					driver.findElement(By.linkText("Add custom fields")).click();
					driver.findElement(By.xpath("(//i[@title='Edit'])[48]")).click();
					driver.findElement(By.xpath("//input[@value='Support End Date']")).sendKeys(endDate);
					driver.findElement(By.name("saveButton")).click();
					driver.close();

					
					
	}

}
