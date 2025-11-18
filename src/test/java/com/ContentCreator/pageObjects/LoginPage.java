package com.ContentCreator.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class LoginPage extends BasePage{

	public LoginPage(WebDriver driver) {
        super();
        // Initialize elements with PageFactory
        PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//input[@placeholder='Enter Email or Username']")
	WebElement email;
	
	@FindBy(xpath="//input[@placeholder='Enter Password']")
	WebElement Password;
	
	@FindBy(xpath="//button[normalize-space()='Next']")
	WebElement SignIn;
	
	@FindBy(xpath="//select[@id='userRole']")
	WebElement selectRole;
	
	@FindBy(xpath="//button[normalize-space()='Submit']")
	WebElement Submit;
	
public void setEmail(String Email){
email.sendKeys(Email);
}
public void setPassword(String Pass) {
	Password.sendKeys(Pass);
	
}
public void clickBtn() {
	SignIn.click();
}
public void selectUserRole(String role) {
    Select select = new Select(selectRole);
    select.selectByVisibleText(role);
}
public void roleSubmit() {
	Submit.click();
}

}
