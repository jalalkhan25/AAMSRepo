package com.ContentCreator.pageObjects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {
	
	@FindBy(xpath="//img[@alt='Add content Icon']")
	WebElement AddContentButton;
	
	public void clickButton() {
		
		AddContentButton.click();
	}
	
	

}
