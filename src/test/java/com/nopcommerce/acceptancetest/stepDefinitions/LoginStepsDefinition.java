package com.nopcommerce.acceptancetest.stepDefinitions;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.apache.log4j.PropertyConfigurator;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import com.nopcommerce.acceptancetest.pageObjects.AddCustomerPage;
import com.nopcommerce.acceptancetest.pageObjects.LoginPage;
import com.nopcommerce.acceptancetest.pageObjects.SearchCustomerPage;
import com.nopcommerce.acceptancetest.utils.BaseClassUtils;

import cucumber.api.java.Before;
import cucumber.api.java.en.*;
import junit.framework.Assert;

public class LoginStepsDefinition extends BaseClassUtils
{
	
	@Before
	public void setup() throws IOException
	{
		Logger=Logger.getLogger("nopCommerce");
		PropertyConfigurator.configure("Log4j.properties");
		
		configProp=new Properties();
		FileInputStream configPropfile=new FileInputStream("config.properties");
		configProp.load(configPropfile);
		
		
		//System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir")+"//src/test/resources/Drivers/chromedriver.exe");
		String br=configProp.getProperty("browser");
		
		if(br.equals("chrome"))
		{
		System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir")+"//src/test/resources/Drivers/chromedriver.exe");
		driver=new ChromeDriver();
		}
		
		Logger.info("****Launching Browser***********");
	}
	
	@Given("User launch Chrome browser")
	public void user_launch_Chrome_browser() {
		
		
		loginpage=new LoginPage(driver);
	}

	@When("User opens URL {string}")
	public void user_opens_URL(String url) {
		driver.get(url);
		Logger.info("****Opeing URL***********");
		driver.manage().window().maximize();
	}

	@When("User login with username as {string} and password as {string}")
	public void user_login_with_username_as_and_password_as(String email, String pwd) {
		Logger.info("****Providing loggin details***********");
		loginpage.enterUsername(email);
		loginpage.enterPwd(pwd);
	}

	@When("Click on login")
	public void click_on_login() {
		loginpage.clickLogin();
	}

	@Then("Page title should be {string}")
	public void page_title_should_be(String title) throws InterruptedException {
		
		if(driver.getPageSource().contains("Login was unsuccessful"))
		{
			driver.close();
			Assert.assertTrue(false);
		}else {
		    Thread.sleep(3000);
			Assert.assertEquals(title, driver.getTitle());
		}
	}

	@When("User clicks on Logout link")
	public void user_clicks_on_Logout_link() throws InterruptedException {
		loginpage.clickLogout();
		Thread.sleep(3000);
	}

	@Then("Close browser")
	public void close_browser() {
		Logger.info("****Closing Browser***********");
		driver.close();

	}
	
	@Then("User can view Dashboard")
	public void user_can_view_Dashboard() {
	    addCust=new AddCustomerPage(driver);
	    Assert.assertEquals("Dashboard / nopCommerce administration", addCust.getPageTitle());
	}

	@When("User clicks on Customers menu")
	public void user_clicks_on_Customers_menu() throws InterruptedException {
		Thread.sleep(3000);
		addCust.clickOnCustomersMenu();
	    
	}

	@When("User clicks on Customers menu item")
	public void user_clicks_on_Customers_menu_item() throws InterruptedException {
		Thread.sleep(3000);
		addCust.clickOnCustomersMenuItem();
	}

	@When("User clicks on Add new button")
	public void user_clicks_on_Add_new_button() {
		addCust.clickOnAddNew();
	    
	}

	@Then("User can view Add new customer page")
	public void user_can_view_Add_new_customer_page() {
		Assert.assertEquals("Add a new customer / nopCommerce administration", addCust.getPageTitle());
	    
	}

	@When("User enter customer info")
	public void user_enter_customer_info() throws InterruptedException {
		Logger.info("****Adding Customer info***********");
		String email=randomString()+"@gmail.com";
	    addCust.setEmail(email);
	    addCust.setPassword("test123");
	    
	    addCust.setFirstName("Pravin");
	    addCust.setLastName("Wakle");
	    addCust.setGender("Male");
	    addCust.setDob("1/22/2023");
	    addCust.setCompanyName("Share");
	    addCust.setAdminContent("Hello");
	   
//	    addCust.setCustomerRoles("Guests");
//	    Thread.sleep(3000);
//	    addCust.setManagerofVendor("Vendor 2");
	    
	}

	@When("User clicks on Save button")
	public void user_clicks_on_Save_button() throws InterruptedException {
		addCust.clickOnSave();
		Thread.sleep(3000);
	    
	}

	@Then("User can view confirmation message {string}")
	public void user_can_view_confirmation_message(String msg) {
		
		Assert.assertTrue(driver.findElement(By.tagName("body")).getText()
				.contains(msg));
	}
	
	
	@When("Enter Customer email")
	public void enter_Customer_email() {
		searchCust=new SearchCustomerPage(driver);
		searchCust.setEmail("victoria_victoria@nopCommerce.com");
	}
	
	@When("Enter Customer first name and last name")
	public void enter_Customer_name() {
		
		Logger.info("****Entering Cust name***********");
		searchCust=new SearchCustomerPage(driver);
		searchCust.setFirstName("Victoria");
		searchCust.setLastName("Terces");
	}

	@When("Click on Search button")
	public void click_on_Search_button() throws InterruptedException {
	   searchCust.clickSearch();
	   Thread.sleep(3000);
	}

	@Then("User should see email in search table")
	public void user_should_see_email_in_search_table() {
	   
		boolean status=searchCust.searchCustomerByEmail("victoria_victoria@nopCommerce.com");
		Assert.assertEquals(true, status);
	}
	
	@Then("User should found name in search table")
	public void user_should_see_name_in_search_table() {
	   
		boolean status=searchCust.searchCustomerByName("Victoria Terces");
		Assert.assertEquals(true, status);
	}
}
