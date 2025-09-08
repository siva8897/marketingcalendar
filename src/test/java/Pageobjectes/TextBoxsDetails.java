package Pageobjectes;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import BasePage.Baseclass;

public class TextBoxsDetails extends Baseclass{

	public TextBoxsDetails(WebDriver driver) {
		super(driver);
		
		
	
	}
	@FindBy(id="name")
	
	public WebElement Name;
	
	@FindBy(xpath="//input[@placeholder=\"Enter EMail\"]")
	
	public WebElement txtemail;
	
	@FindBy(id="phone")
	
	public WebElement txtPhone;
	
	@FindBy(id="textarea")
	
	WebElement txtTextArea;
	
	
	public void setName(String txtName) {
		
		Name.sendKeys(txtName);
	}
	
	public void setEmail(String email) {
		
		txtemail.sendKeys(email);
	}
	
	public void setPhone(String phone) {
		
		txtPhone.sendKeys(phone);
	}
	
	public void setTextArear(String textarea) {
		
		txtTextArea.sendKeys(textarea);
	}

}
