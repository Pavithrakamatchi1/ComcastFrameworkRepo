package assertions;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Flipkart {
	@Test
	public void homepageTest() throws Throwable {

	
	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	driver.get("https://www.flipkart.com/");
	driver.manage().window().maximize();
	System.out.println(driver.getTitle());
	driver.findElement(By.name("q")).sendKeys("mobiles",Keys.ENTER);
	List<WebElement> elements = driver.findElements(By.className("KzDlHZ"));
	for(WebElement element :elements ) {
		element.click();
	}
	
	String parentid = driver.getWindowHandle();
	Set<String> allwindowsid = driver.getWindowHandles();
	allwindowsid.remove(parentid);
	for(String windowId:allwindowsid) {
		driver.switchTo().window(windowId);
		if(driver.getTitle().contains("vivo")) {
			System.out.println(driver.getTitle());
		}
		else {
			driver.close();
		}
	}

}
}
