package com.nopcommerce.acceptancetest.pageObjects;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	public WebDriver ldriver;
	
	public LoginPage(WebDriver rdriver)
	{
		ldriver=rdriver;
		PageFactory.initElements(rdriver,this);
	}
	
	@FindBy(xpath="//div[@class='page login-page']//input[@name='Email']")
	WebElement emailField;
	
	@FindBy(xpath="//div[@class='page login-page']//input[@name='Password']")
	WebElement pwdField;
	
	@FindBy(xpath="//div[@class='page login-page']//button[@type='submit']")
	WebElement loginButton;

	@FindBy(xpath="//a[contains(text(),'Logout')]")
	WebElement logoutButton;
	
	public void enterUsername(String uname) {
		emailField.clear();
		emailField.sendKeys(uname);
	}
	
	public void enterPwd(String pwd) {
		pwdField.clear();
		pwdField.sendKeys(pwd);
	}
	
	public void clickLogin() {
		loginButton.click();
	}
	
	public void clickLogout() {
		logoutButton.click();
	}


}
