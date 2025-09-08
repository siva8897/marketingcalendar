package TestCases;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Pageobjectes.TextBoxsDetails;

public class TC_001TextBoxDetails extends BaseDetails {
	
	public TextBoxsDetails tDetails;

	@Test
	public void TextBoxTesting() {

		tDetails = new TextBoxsDetails(driver);

		tDetails.setName("Puneeth");
		
		tDetails.setEmail("test@gmail.com");
		
		tDetails.setTextArear("hydarabad pincode533121, kukataplly");
		tDetails.setPhone("897374834");
	}

}
