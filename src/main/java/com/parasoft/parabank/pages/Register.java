package com.parasoft.parabank.pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Register {
	WebDriver driver;
	@FindBy(id="customer.firstName")
	WebElement firstNametextbox;
	@FindBy(id="customer.lastName")
	WebElement lastNameTextbox;
	@FindBy(xpath="//input[contains(@id,'street')]")
	WebElement Address;
	@FindBy(xpath="//input[contains(@id,'city')]")
	WebElement City;
	@FindBy(name="customer.address.state")
	WebElement State;
	@FindBy(id="customer.address.zipCode")
	WebElement zipCode;
	@FindBy(id="customer.phoneNumber")
	WebElement phoneNumber;
	@FindBy(css="input[name*='ssn']")
	WebElement SSN;
	@FindBy(id="customer.username")
	WebElement userNametextbox;
	@FindBy(id="customer.password")
	WebElement Password;
	@FindBy(xpath="(//input[@type='password'])[3]")
	WebElement confirmpswd;
	@FindBy(xpath="//input[@value='Register']")
	WebElement registerButton;
	@FindBy(xpath="//span[@class='error']")
	List<WebElement> errorMessages;
	@FindBy(id="rightPanel")
	WebElement successmsg;
	
	public void Register(String Firstname, String LastName, String address, String city, String state, String ZipCode, String phn, String ssnno, String UserName, String pswd, String Confirmpwd) {
		firstNametextbox.sendKeys(Firstname);
		lastNameTextbox.sendKeys(LastName);
		Address.sendKeys(address);
		City.sendKeys(city);
		State.sendKeys(state);
		zipCode.sendKeys(ZipCode);
		phoneNumber.sendKeys(phn);
		SSN.sendKeys(ssnno);
		userNametextbox.sendKeys(UserName);
		Password.sendKeys(pswd);
		confirmpswd.sendKeys(Confirmpwd);
		
	}
	public void clickOnRegButton() {
		registerButton.click();
	}
public String getErrorMessages() {
	for(WebElement msg : errorMessages) {
		String errormsg = msg.getText();
		return errormsg;
	}
	return null;	

}

public String successRegMsg() {
	String msg = successmsg.getText();
	return msg;
}
public Register(WebDriver driver) {
	PageFactory.initElements(driver, this);
}
}
