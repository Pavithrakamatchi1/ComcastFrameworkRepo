package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Organizationinfopage {
	WebDriver driver;
	public Organizationinfopage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(className = "text-truncate mb-0 text-decoration-none text-dark-0 font-20 hover-primary") 
	private WebElement headermsg;

	public WebElement getHeadermsg() {
		return headermsg;
	}
	
	

}
