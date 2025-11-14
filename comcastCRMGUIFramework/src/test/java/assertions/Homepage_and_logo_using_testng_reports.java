package assertions;

import java.lang.reflect.Method;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Homepage_and_logo_using_testng_reports {

	@Test
	public void homepageTest(Method mtd) throws Throwable {
		
		Reporter.log(mtd.getName()+"Test Start",true);
		String expectedpage="Contacts page";
		
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://crmaccess.vtiger.com/");
		driver.manage().window().maximize();
		driver.findElement(By.className("custom-login")).click();

		driver.findElement(By.name("username")).sendKeys("k.pavithraaaa@gmail.com");
		driver.findElement(By.name("password")).sendKeys("Pavithra1@");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(3000);
		
		String actTitle=driver.getTitle();
		Reporter.log(actTitle,true);
		
		//Hard assert
		Assert.assertEquals( expectedpage, actTitle);
		driver.close();
	
		Reporter.log(mtd.getName()+"Test End",true);

}

@Test
public void verifyLogoTest(Method mtd) throws Throwable {	
	Reporter.log(mtd.getName()+"Test Start",true);
	
	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	driver.get("https://crmaccess.vtiger.com/");
	driver.manage().window().maximize();
	driver.findElement(By.className("custom-login")).click();

	driver.findElement(By.name("username")).sendKeys("k.pavithraaaa@gmail.com");
	driver.findElement(By.name("password")).sendKeys("Pavithra1@");
	driver.findElement(By.xpath("//button[@type='submit']")).click();
	Thread.sleep(3000);
	
	Boolean status=driver.findElement(By.xpath("//img[@style='width: 6.25rem; max-height: 2.2rem;']")).isEnabled();
	
	//Hard assert
	Assert.assertTrue(status);
	Reporter.log(mtd.getName()+"Test End",true);
		
	}
}



