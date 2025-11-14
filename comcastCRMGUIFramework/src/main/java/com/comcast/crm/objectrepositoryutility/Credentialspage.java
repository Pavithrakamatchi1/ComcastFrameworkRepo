package com.comcast.crm.objectrepositoryutility;
/**
 * test class for contact module
 * @author kpavi
 */

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Credentialspage {
	WebDriver driver;
	
	public Credentialspage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath = "//input[@name='username']")
	private WebElement usernameEdt;
	
	@FindBy(name="password")
	private WebElement passwordEdt;
	
	@FindBy(xpath = "//button[text()='Sign in']")
	private WebElement loginBtn;
	

	public WebElement getUsernameEdt() {
		return usernameEdt;
	}


	


	public WebElement getPasswordEdt() {
		return passwordEdt;
	}

	public WebElement getLoginBtn() {
		return loginBtn;
	}
	public void navigatetologinToapp(String email,String password) throws Throwable {
		usernameEdt.sendKeys(email);
		passwordEdt.sendKeys(password);
		loginBtn.click();
		Thread.sleep(3000);
	}
}
