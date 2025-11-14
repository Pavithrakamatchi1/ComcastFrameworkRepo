package com.comcast.crm.orgtest;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.comcast.crm.generic.Fileutility.ExcelUtility;
import com.comcast.crm.generic.Fileutility.Fileutility;
import com.comcast.crm.generic.webdriverutility.Javautility;
import com.comcast.crm.objectrepositoryutility.Creatingneworganization;
import com.comcast.crm.objectrepositoryutility.Home;
import com.comcast.crm.objectrepositoryutility.Login;
import com.comcast.crm.objectrepositoryutility.Organizationinfopage;
import com.comcast.crm.objectrepositoryutility.Organizationpage;

public class Deleteorgtest {

	public static void main(String[] args) throws Throwable {

		   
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
							
							String orgName=eLib.getDatafromexcel("org", 19, 2)+jLib.getRandomnumber();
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
								Login lp=new Login(driver);
								lp.loginToapp(EMAIL, PASSWORD);
								
								
								//step 2"navigate to organization module
								Home hp=new Home(driver);
								hp.getOrgLink().click();
								
								//step 3:click on add organization
								Organizationpage onp=new Organizationpage(driver);
								onp.getCreateNeworgBtn().click();
								//step 4:enter all details and create new organization
								Creatingneworganization cnop=new Creatingneworganization(driver);
								cnop.createorg(orgName);
								//step 5:verify header msg expected result
								Organizationinfopage oip=new Organizationinfopage(driver);
								String actOrgName=oip.getHeadermsg().getText();
								if(actOrgName.contains(orgName)) {
									System.out.println(orgName+ "name is verified==PASS");
								}else {
									System.out.println(orgName+ "name is not verified==FAIL");
									
								}
								//go back to organizations page
								hp.getOrgLink().click();
								
								//search for organization
								onp.getSearchbtn().sendKeys(orgName,Keys.ENTER);
								//in dynamic web table select and delete org
								onp.getTextbtn().click();
								onp.getDeletebtn().click();
								
								
								//logout
								hp.logout();
								
	}

}
