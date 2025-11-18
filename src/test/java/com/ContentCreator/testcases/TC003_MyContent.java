package com.ContentCreator.testcases;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;
import com.ContentCreator.pageObjects.MyContents;

public class TC003_MyContent {
	public WebDriver driver;
 @Test
 public void testFullContentCreation() {
     MyContents contentPage = new MyContents(driver);
     contentPage.enterTitle("Test Advisory Title");
     contentPage.selectDomain("Agriculture");
     contentPage.selectSubDomain("Cereals");
     contentPage.selectCommodity("Adley Millet");
     contentPage.selectState("Andaman & Nicobar");
     contentPage.selectDistrict("Nicobars");
     contentPage.clickSaveProgress();
     contentPage.selectProblemType("Abiotic Stress Management");
     contentPage.selectProblemDetail("Select any problem detail");
     contentPage.enterApplicableConditions("Dry weather");
     contentPage.enterSymptoms("Wilting leaves");
     contentPage.enterStartPeriod("-10");
     contentPage.enterEndPeriod("200");
     contentPage.selectSeason("Kharif");
     contentPage.enterAdvisory("Apply water regularly");
     contentPage.enterKeywords("drought, wilting");
     contentPage.enterDescription("Description about managing abiotic stress in Kharif season.");
     contentPage.clickProgress();
     
}
	
	
	

}

