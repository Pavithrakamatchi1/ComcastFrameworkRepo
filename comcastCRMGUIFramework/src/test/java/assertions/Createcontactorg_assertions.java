package assertions;

	

	import org.testng.Assert;
import org.testng.annotations.Test;

	import com.comcast.crm.objectrepositoryutility.Baseclass;
	import com.comcast.crm.objectrepositoryutility.Contactinfopage;
	import com.comcast.crm.objectrepositoryutility.Contactnew;
	//import com.comcast.crm.objectrepositoryutility.Home;

	public class Createcontactorg_assertions extends Baseclass {

		@Test
		public void createcontactwithorg() throws Throwable {

		//	Home hp = new Home(driver);

			// click on create contact button
			Contactnew cp = new Contactnew(driver);
			cp.getContactbtn().click();
			// enter all the details and create new contact
			String Contactlastname = eLib.getDatafromexcel("org", 16, 3) + jLib.getRandomnumber();
			String Orgname = eLib.getDatafromexcel("org", 16, 2) + jLib.getRandomnumber();

			cp.createcontact(Contactlastname, Orgname);
			// verify header info
			Contactinfopage ip = new Contactinfopage(driver);
			String actHeader = ip.getHeadermsg().getText();
			Boolean status=actHeader.contains(Contactlastname);
			Assert.assertEquals(status, true);
			
			
			

		}
	}



