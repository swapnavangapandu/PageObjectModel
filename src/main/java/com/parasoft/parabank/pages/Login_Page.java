package com.parasoft.parabank.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Login_Page {
	@FindBy (name="username")
	WebElement usernametextbox;
	@FindBy (name="password")
	WebElement passwordtextbox;
	@FindBy(xpath="//input[@value='Log In']")
	WebElement Loginbutton;
	@FindBy(linkText="Forgot login info?")
	WebElement ForgotLoginbutton;
	@FindBy(linkText="Register")
	WebElement Registerbutton;
}
