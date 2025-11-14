package com.comcast.crm.orgtest;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

import com.comcast.crm.generic.Fileutility.ExcelUtility;
import com.comcast.crm.generic.Fileutility.Fileutility;
import com.comcast.crm.generic.webdriverutility.Javautility;

public class CreateorgwithType {

	

		public static void main(String[] args) throws Throwable {
			   
			//read common data from property file
			Fileutility fLib=new Fileutility(); //creating object
			ExcelUtility eLib=new ExcelUtility();
			Javautility jLib=new Javautility();

			//FileInputStream fis=new FileInputStream("./configAppdata/commondata1.properties");
					//Properties pobj=new Properties();
					//pobj.load(fis);
					
					String URL=fLib.getDatafrompropertiesfile("url");
			        String BROWSER=fLib.getDatafrompropertiesfile("browser");
					String EMAIL=fLib.getDatafrompropertiesfile("email");
					String PASSWORD=fLib.getDatafrompropertiesfile("password");
					
					//generate the random number
					//Random random=new Random();
					//int randomInt=random.nextInt(1000);//setting max limit
					
					//Read Testscript data from Excel sheet
					
				//	FileInputStream fis1=new FileInputStream("./testdata/testScriptdata.xlsx");
						//	Workbook wb=WorkbookFactory.create(fis1);
							//Sheet sh=wb.getSheet("org");
							//Row row=sh.getRow(4);
							//String orgName=row.getCell(2).toString()+randomInt;
							//String AssignedTo=row.getCell(3).toString();
							//wb.close();
					String orgName=eLib.getDatafromexcel("org", 4, 2)+jLib.getRandomnumber();
					String AssignedTo=eLib.getDatafromexcel("org", 4, 3);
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
						
						//step 2"navigate to organization module
						driver.findElement(By.linkText("Organizations")).click();
						
						//step 3:click on add organization
						driver.findElement(By.id("Accounts_listView_addRecord")).click();
						//step 4:enter all details and create new organization
						driver.findElement(By.xpath("//input[@name='accountname']")).sendKeys(orgName);
						WebElement element=driver.findElement(By.linkText("k pavithra"));
						Select sel=new Select(element);
						sel.selectByVisibleText(AssignedTo);
						driver.findElement(By.xpath("//button[text()='Save']")).click();
						Thread.sleep(2000);
						//logout
						driver.quit();
					
						
		}	
}


