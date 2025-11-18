package com.ContentCreator.testcases;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import com.ContentCreator.pageObjects.HomePage;

public class TC002_HomePage {
	
	
	  public WebDriver driver;
	  

		
		
		
		@Test
		public void homePage() throws InterruptedException {
			HomePage hp=new HomePage();
			Thread.sleep(2000);
			hp.clickButton();
			
		
		}

}
