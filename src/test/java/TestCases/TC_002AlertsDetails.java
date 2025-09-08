package TestCases;

import org.testng.annotations.Test;

import Pageobjectes.AlertsDetails;

public class TC_002AlertsDetails extends BaseDetails {

	public AlertsDetails aDetails;

	@Test
	public void AlertHandeling() {
		
		//testing calendar

		aDetails = new AlertsDetails(driver);

		aDetails.AlertHandel();

		aDetails.setConfirmButton();

		System.out.println(aDetails.setPrompt());
	}

}
