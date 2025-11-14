package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Organizationpage {
	WebDriver driver;
	public Organizationpage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(linkText ="Add Organization")
	private WebElement createNeworgBtn;
	
	@FindBy(xpath = "(//input[@placeholder='Search'])[1]")
	private WebElement Searchbtn;
	
	@FindBy(xpath="//a[text()='Facebook_575']")
	private WebElement Textbtn;
	
	@FindBy(name="delete")
	private WebElement deletebtn;
	
	
	public WebElement getDeletebtn() {
		return deletebtn;
	}


	public WebElement getTextbtn() {
		return Textbtn;
	}


	public WebElement getSearchbtn() {
		return Searchbtn;
	}


	public WebElement getCreateNeworgBtn() {
		return createNeworgBtn;
	}
	
}
