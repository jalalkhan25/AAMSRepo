package com.ContentCreator.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MyContents extends BasePage {
	private WebDriver driver;
	private WebDriverWait wait;

	
	public MyContents(WebDriver driver) {
        super();
        // Initialize elements with PageFactory
        PageFactory.initElements(driver, this);
	}
	
	    // Title field
        @FindBy(xpath = "//input[@placeholder='Maximum 15 words']")
        private WebElement titleInput;
	    // Generic locators for dynamic selection
	    @FindBy(xpath = "//span[text()='%s']/ancestor::div[2]//input[@type='radio']")
	    private WebElement domainRadioTemplate;
	    
	    @FindBy(xpath = "//p[text()='%s']/ancestor::div[2]//input[@type='radio']")
	    private WebElement subDomainRadioTemplate;
	    
	    @FindBy(xpath = "//h3[text()='%s']/following-sibling::input[@type='radio']")
	    private WebElement commodityRadioTemplate;
	    
	    @FindBy(xpath = "//button[contains(text(), 'Andaman & Nicobar')]")
	    private WebElement stateDropdown;
	    
	    @FindBy(xpath = "//button[contains(text(), 'Select districts')]")
	    private WebElement districtDropdown;
	    
	    @FindBy(xpath = "//button[text()='Save Progress']")
	    private WebElement saveProgressButton;
       
	 // Dynamic locators for dropdowns
	    @FindBy(xpath = "//select[contains(@class, 'focus:ring-blue-500')]")
	    private WebElement problemTypeDropdown;
	    
	    @FindBy(xpath = "//select[contains(@class, 'focus:ring-blue-500')][2]")
	    private WebElement problemDetailDropdown;
	    
	    @FindBy(xpath = "//select[contains(@class, 'focus:ring-blue-500')][3]")
	    private WebElement seasonDropdown;
	    
	    // Input fields and textarea
	    @FindBy(xpath = "//input[@placeholder='Enter conditions']")
	    private WebElement applicableConditionsInput;
	    
	    @FindBy(xpath = "//input[@placeholder='Enter symptoms']")
	    private WebElement symptomsInput;
	    
	    @FindBy(xpath = "//input[@placeholder='Start Period ~ -30']")
	    private WebElement startPeriodInput;
	    
	    @FindBy(xpath = "//input[@placeholder='End Period ~ 366']")
	    private WebElement endPeriodInput;
	    
	    @FindBy(xpath = "//textarea[@placeholder='Maximum 250 characters']")
	    private WebElement advisoryTextarea;
	    
	    @FindBy(xpath = "//input[@placeholder='Enter keyword here']")
	    private WebElement keywordsInput;
	    
	    @FindBy(xpath = "//textarea[@placeholder='Maximum 250 words']")
	    private WebElement descriptionTextarea;
	    
	    @FindBy(xpath = "//button[text()='Save Progress']")
	    private WebElement saveButton;
	   
	  //Action Method
	    
	    public void enterTitle(String title) {
	        titleInput.clear();
	        titleInput.sendKeys(title);
	    }
	    // Dynamic Action Methods
	     public void selectDomain(String domainName) {
	        String xpath = String.format("//span[text()='%s']/ancestor::div[2]//input[@type='radio']", domainName);
	        WebElement domainRadio = driver.findElement(new org.openqa.selenium.By.ByXPath(xpath));
			wait.until(ExpectedConditions.elementToBeClickable(domainRadio)).click();
	    }
	    
	    public void selectSubDomain(String subDomainName) {
	        String xpath = String.format("//p[text()='%s']/ancestor::div[2]//input[@type='radio']", subDomainName);
	        WebElement subDomainRadio = driver.findElement(new org.openqa.selenium.By.ByXPath(xpath));
	        wait.until(ExpectedConditions.elementToBeClickable(subDomainRadio)).click();
	    }
	    
	    public void selectCommodity(String commodityName) {
	        String xpath = String.format("//h3[text()='%s']/following-sibling::input[@type='radio']", commodityName);
	        WebElement commodityRadio = driver.findElement(new org.openqa.selenium.By.ByXPath(xpath));
	        wait.until(ExpectedConditions.elementToBeClickable(commodityRadio)).click();
	    }
	    
	    public void selectState(String state) {
	        stateDropdown.click();
	        // Note: This is a placeholder; actual selection may require handling a dropdown menu
	       
	    }
	    
	    public void selectDistrict(String district) {
	        districtDropdown.click();
	          }
	    
	    public void clickSaveProgress() {
	        wait.until(ExpectedConditions.elementToBeClickable(saveProgressButton)).click();
	    }
	  
 
    public void selectProblemType(String problemType) {
     Select select = new Select(problemTypeDropdown);
     select.selectByVisibleText(problemType);
    }
 
     public void selectProblemDetail(String problemDetail) {
     Select select = new Select(problemDetailDropdown);
     select.selectByVisibleText(problemDetail);
    }
 
      public void selectSeason(String season) {
     Select select = new Select(seasonDropdown);
     select.selectByVisibleText(season);
   }
 
    public void enterApplicableConditions(String conditions) {
     applicableConditionsInput.clear();
     applicableConditionsInput.sendKeys(conditions);
   }
 
    public void enterSymptoms(String symptoms) {
     symptomsInput.clear();
     symptomsInput.sendKeys(symptoms);
    }
 
     public void enterStartPeriod(String startPeriod) {
     startPeriodInput.clear();
     startPeriodInput.sendKeys(startPeriod);
     }
 
      public void enterEndPeriod(String endPeriod) {
     endPeriodInput.clear();
     endPeriodInput.sendKeys(endPeriod);
    }
 
     public void enterAdvisory(String advisory) {
     advisoryTextarea.clear();
     advisoryTextarea.sendKeys(advisory);
    }
 
    public void enterKeywords(String keywords) {
     keywordsInput.clear();
     keywordsInput.sendKeys(keywords);
    }
 
 public void enterDescription(String description) {
     descriptionTextarea.clear();
     descriptionTextarea.sendKeys(description);
 }
 
 public void clickProgress() {
     wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();
 } 
}
	