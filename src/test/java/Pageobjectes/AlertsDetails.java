package Pageobjectes;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

import BasePage.Baseclass;

public class AlertsDetails extends Baseclass {

	public AlertsDetails(WebDriver driver) {
		super(driver);

	}

	@FindBy(id = "alertBtn")

	WebElement btnAlert;

	@FindBy(id = "confirmBtn")

	WebElement btnConfirm;

	@FindBy(id = "promptBtn")

	WebElement btnPrompt;

	public void AlertHandel() {

		btnAlert.click();

		driver.switchTo().alert().accept();

	}

	public void setConfirmButton() {

		btnConfirm.click();

		driver.switchTo().alert().dismiss();
	}

	public String setPrompt() {

		btnPrompt.click();

		String data = driver.switchTo().alert().getText();

		return data;

	}

}
