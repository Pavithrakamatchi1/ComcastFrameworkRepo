package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Creatingneworganization {
	
	WebDriver driver;
	public Creatingneworganization(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

 @FindBy(name="accountname")
 private WebElement orgNameEdt;
 
 @FindBy(linkText = "Save")
 private WebElement saveBtn;

public WebElement getOrgNameEdt() {
	return orgNameEdt;
}

public WebElement getSaveBtn() {
	return saveBtn;
}

public void createorg(String Orgname) {
	orgNameEdt.sendKeys(Orgname);
	saveBtn.click();
}
}
