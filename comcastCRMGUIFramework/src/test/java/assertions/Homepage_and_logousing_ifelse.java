package assertions;

import java.lang.reflect.Method;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Homepage_and_logousing_ifelse {
	@Test
	public void homepageTest(Method mtd) throws Throwable {
		
		System.out.println(mtd.getName()+"Test Start");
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
		System.out.println(actTitle);
		
		if(actTitle.trim().equals(expectedpage)) {
			System.out.println(expectedpage+" Page is verified==PASS");
		}else {
			System.out.println(expectedpage+" Page is not verified==FAIL");

		}
		System.out.println(mtd.getName()+"Test End");

	}
	
	@Test
	public void verifyLogoTest(Method mtd) throws Throwable {	
		System.out.println(mtd.getName()+"Test Start");
		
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
		
		if(status) {
			System.out.println(" Logo is verified==PASS");
		}else {
			System.out.println(" Logo is not verified==Fail");

		}
		System.out.println(mtd.getName()+"Test End");
			
		}
	}
//we intentionally failed the 1st testcase by giving the title as different from website. its showing test case==fail, but in result its not showing it as failure. Because if else will not have the capability to fail the testng suite. so we for assertions.


