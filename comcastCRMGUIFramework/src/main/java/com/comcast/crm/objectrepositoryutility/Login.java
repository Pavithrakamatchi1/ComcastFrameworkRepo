package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.crm.generic.webdriverutility.Webdriverutility;

public class Login extends Webdriverutility{
	WebDriver driver;
	//Rule 1:create a separate java class
	//Rule 2:Object creation
	public Login(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	

	
	@FindBy(className = "custom-login")
	private WebElement loginEdt;
	


	

		//Rule 5:Provide action
		public void loginToapp(String url) {
			waitForpagetoload(driver);
			
			loginEdt.click();
		
		
	}
	

}
