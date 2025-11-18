package com.ContentCreator.testcases;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.ContentCreator.pageObjects.LoginPage;

public class TC001_AccountLogin {
  public WebDriver driver;
  
	

	public class LoginTest extends TestBase {
		public LoginTest() throws IOException {
			
			super();
		}
		
		WebDriver driver;	
		
	    
	    @Test
	    public void accountLogin_KKChaturvedi() throws InterruptedException {
	        LoginPage loginPage = new LoginPage(driver);
	        loginPage.setEmail(prop.getProperty("validEmail"));
	        loginPage.setPassword(prop.getProperty("validPassword"));
	        loginPage.clickBtn();
	        Thread.sleep(3000);
	        loginPage.selectUserRole("Content Creator");
	        Thread.sleep(1000);
	        loginPage.roleSubmit();
	        
	        // Add assertion (e.g., check for dashboard or success message)
	        // Example: Assert.assertTrue(driver.getPageSource().contains("Dashboard"));
	    }
	    
	    @Test(enabled=false)
	    public void accountLogin_SBLal() {
	        LoginPage loginPage = new LoginPage(driver);
	        loginPage.setEmail("sb.Lal@icar.gov.in");
	        loginPage.setPassword("password");
	        loginPage.clickBtn();
	        // Add assertion (e.g., check for dashboard or success message)
	        // Example: Assert.assertTrue(driver.getPageSource().contains("Dashboard"));
	    }
	    
	    @Test(enabled=false)
	    public void accountLogin_MukeshKumar() {
	        LoginPage loginPage = new LoginPage(driver);
	        loginPage.setEmail("mukesh.kumar@icar.gov.in");
	        loginPage.setPassword("password");
	        loginPage.clickBtn();
	        // Add assertion (e.g., check for dashboard or success message)
	        // Example: Assert.assertTrue(driver.getPageSource().contains("Dashboard"));
	    }
	    
	    @Test(enabled=false)
	    public void accountLogin_SanjeevKumar() {
	        LoginPage loginPage = new LoginPage(driver);
	        loginPage.setEmail("sanjeev.kumar@icar.gov.in");
	        loginPage.setPassword("password");
	        loginPage.clickBtn();
	        // Add assertion (e.g., check for dashboard or success message)
	        // Example: Assert.assertTrue(driver.getPageSource().contains("Dashboard"));
	    }
	}
	
	
	
	
	
	
	
}
