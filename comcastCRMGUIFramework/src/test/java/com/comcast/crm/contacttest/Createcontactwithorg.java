package com.comcast.crm.contacttest;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;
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

public class Createcontactwithorg {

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
				//Row row=sh.getRow(16);
				//String Orgname=row.getCell(2).toString()+randomInt;
				//String Contactlastname=row.getCell(3).toString()+randomInt;

				//wb.close();
		String Orgname=eLib.getDatafromexcel("org", 16, 2)+jLib.getRandomnumber();
		String Contactlastname=eLib.getDatafromexcel("org", 16, 3)+jLib.getRandomnumber();
		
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
			
			driver.findElement(By.linkText("Organizations")).click();
			driver.findElement(By.id("Accounts_listView_addRecord")).click();
			driver.findElement(By.xpath("//input[@name='accountname']")).sendKeys(Orgname);
			driver.findElement(By.xpath("//button[text()='Save']")).click(); //creating organization
			driver.findElement(By.id("previewBack")).click();
			
			driver.findElement(By.xpath("//span[@title='Contacts']")).click();
			driver.findElement(By.xpath("//div[@id='Contacts_listView_addRecord']")).click();//creating contact
			driver.findElement(By.xpath("//input[@name='lastname']")).sendKeys(Contactlastname);
			driver.findElement(By.xpath("//span[@title='Select']")).click();
			driver.findElement(By.xpath("//a[text()='"+Orgname+"']")).click();
			driver.findElement(By.xpath("(//button[@type='button'])[10]")).click();
			driver.findElement(By.xpath("//button[text()='Save']")).click();
	}

}
