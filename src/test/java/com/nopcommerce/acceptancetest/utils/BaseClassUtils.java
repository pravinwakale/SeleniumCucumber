package com.nopcommerce.acceptancetest.utils;

import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;

import com.nopcommerce.acceptancetest.pageObjects.AddCustomerPage;
import com.nopcommerce.acceptancetest.pageObjects.LoginPage;
import com.nopcommerce.acceptancetest.pageObjects.SearchCustomerPage;

public class BaseClassUtils {
	
	public WebDriver driver;
	public LoginPage loginpage;
	public AddCustomerPage addCust;
	public SearchCustomerPage searchCust;
	public static Logger Logger;
	public Properties configProp;
	
	//Generated unique email id
	public static String randomString()
	{
		String generatedString1=RandomStringUtils.randomAlphabetic(5);
		return generatedString1;
	}
	

}
