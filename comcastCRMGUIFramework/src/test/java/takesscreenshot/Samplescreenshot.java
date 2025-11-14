package takesscreenshot;

import java.io.File;
import java.io.IOException;
import java.util.logging.FileHandler;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Samplescreenshot {
	
	@Test
	
	public void amazonTest() throws Throwable {
		WebDriver driver=new ChromeDriver();
		driver.get("http://amazon.com");
		
		//step 1: creating object to eventfiring webdriver
		
		TakesScreenshot ts=(TakesScreenshot)driver;
		File srcfile=ts.getScreenshotAs(OutputType.FILE);
		File destfile=new File("./screenshots/test.png");
		org.openqa.selenium.io.FileHandler.copy(srcfile, destfile);
		
		
		
	}

}
