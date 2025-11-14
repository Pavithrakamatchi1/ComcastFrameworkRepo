package extentreports;

import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.comcast.crm.listenerutility.Listenerimpclass;

@Listeners(com.comcast.crm.listenerutility.Listenerimpclass.class)

public class AddscreenshotToReport extends Listenerimpclass{
	
	@Test
	public void createContactTest(){
		WebDriver driver=new ChromeDriver();
		driver.get("https://crmaccess.vtiger.com/");

		TakesScreenshot ts=(TakesScreenshot)driver;
		String srcfile=ts.getScreenshotAs(OutputType.BASE64);
		ExtentTest test=report.createTest("createContactTest");
		
		test.log(Status.INFO,"login to app");
		test.log(Status.INFO,"navigate to contact page");

		test.log(Status.INFO,"create contact");
		if("HDFCdd".equals("HDFC")) {
			test.log(Status.PASS,"contact is created");
		}else {

			test.addScreenCaptureFromBase64String(srcfile, "errorfile");
		}



	}

}
