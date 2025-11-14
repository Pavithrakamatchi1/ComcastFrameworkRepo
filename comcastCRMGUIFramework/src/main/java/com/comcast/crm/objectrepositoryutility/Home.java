package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Home {
	WebDriver driver;
	public Home(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(linkText="Organizations")
	private WebElement orgLink;
	
	@FindBy(linkText = "Contacts")
	private WebElement contactLink;
	
	
	@FindBy(id = "menu")
	private WebElement menuLink;
	
	@FindBy(linkText = "Campaigns")
	private WebElement compaignsLink;
	
	@FindBy(xpath ="(//span[contains(text(),'k ')])[1]")
	private WebElement profileLink;
	
	@FindBy(xpath = "//i[@id='previewBack']")
	private WebElement backbtn;
	
	@FindBy(xpath = "(//div[contains(@class,'justify-content-center')])[10]")
	private WebElement logoutLink;


	public WebElement getOrgLink() {
		return orgLink;
	}

	public WebElement getContactLink() {
		return contactLink;
	}

	public WebElement getMenuLink() {
		return menuLink;
	}

	public WebElement getCompaignsLink() {
		return compaignsLink;
		
	
	}
	
	

	public WebElement getLogoutLink() {
		return logoutLink;
	}

	public WebElement getProfileLink() {
		return profileLink;
	}

	public WebElement getBackbtn() {
		return backbtn;
	}

	public void navigateToCampaignPage() {
		Actions action=new Actions(driver);
		action.moveToElement(menuLink).perform();
		compaignsLink.click();
		
	}
	public void logout() throws InterruptedException {
		//backbtn.click();
		
		profileLink.click();
		//Actions action=new Actions(driver);
		//action.moveToElement(profileLink).build().perform();
		logoutLink.click();
		Thread.sleep(3000);
	
	}
	
}
