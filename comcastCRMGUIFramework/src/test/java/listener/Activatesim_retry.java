package listener;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.comcast.crm.objectrepositoryutility.Baseclass;

public class Activatesim_retry extends Baseclass{
	@Test(retryAnalyzer = com.comcast.crm.listenerutility.Retrylistenerimpclass.class)
	public void activateSim(){
		String actTitle = driver.getTitle();

		Assert.assertEquals(actTitle, "Login");
		System.out.println("step-1");
		System.out.println("step-2");
		System.out.println("step-3");
		System.out.println("step-4");

		
	}

}
