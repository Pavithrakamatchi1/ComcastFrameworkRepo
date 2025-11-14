package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Contactnew {
	WebDriver driver;

	public Contactnew(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//div[@title='Add Contact']")
	private WebElement contactbtn;
	@FindBy(xpath = "//input[@name='lastname']")
	private WebElement lastnamebtn;

	@FindBy(xpath = "//span[@title='Create']")
	private WebElement plusbtn;
	
	@FindBy(xpath = "//input[@name='accountname']")
	private WebElement orgbtn;
	
	@FindBy(xpath ="//button[contains(text(),'Yes')]")
	private WebElement yesbtn;
	
	@FindBy(xpath = "(//button[text()='Save'])[2]")
	private WebElement saveBtn;
	
	@FindBy(xpath = "(//button[text()='Save'])[1]")
	private WebElement saveBtn1;

	public WebElement getSaveBtn1() {
		return saveBtn1;
	}

	public WebElement getSelectbtn() {
		return plusbtn;
	}

	public WebElement getOrgbtn() {
		return orgbtn;
	}

	public WebElement getYesbtn() {
		return yesbtn;

	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}

	public WebElement getContactbtn() {
		return contactbtn;
	}

	public WebElement getCreatecontact() {
		return lastnamebtn;
	}

	public void createcontact(String Contactlastname, String Orgname) {
		lastnamebtn.sendKeys(Contactlastname);
		plusbtn.click();
		orgbtn.sendKeys(Orgname);
		saveBtn.click();
		yesbtn.click();
		saveBtn1.click();
		
		
	}

}
