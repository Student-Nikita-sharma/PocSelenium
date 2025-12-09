package tests;



import comman.BaseSetUp;
import comman.ProductUtility;

import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;

public class LeftpannelsmokeTest extends BaseSetUp{
	//ChromeDriver driver;
	
  @Test
  public void verifyAdminPageVisibility() throws Exception 
  {
	  ProductUtility productUtility = new ProductUtility();
	  productUtility.clickOnLeftPanelTab("Admin");
	  productUtility.validateDashBoardHeader("Admin");
	  productUtility.clickOnLeftPanelTab("PIM");
	  productUtility.validateDashBoardHeader("PIM");
	  productUtility.clickOnLeftPanelTab("Leave");
	  productUtility.validateDashBoardHeader("Leave");
	  productUtility.clickOnLeftPanelTab("Time");
	  productUtility.validateDashBoardHeader("Time");
	  
	  productUtility.clickOnLeftPanelTab("Recruitment");
	  productUtility.validateDashBoardHeader("Recruitment");
	  
	  productUtility.clickOnLeftPanelTab("My Info");
	  productUtility.validateDashBoardHeader("My Info");
	  
	  
	  productUtility.clickOnLeftPanelTab("Performance");
	  productUtility.validateDashBoardHeader("Performance");
	  
	  productUtility.clickOnLeftPanelTab("Dashboard");
	  productUtility.validateDashBoardHeader("Dashboard");
	  
	  
//	  productUtility.clickOnLeftPanelTab("Directory");
//	  productUtility.validateDashBoardHeader("Directory");
	  
	  
	  productUtility.clickOnLeftPanelTab("Claim");
	  productUtility.validateDashBoardHeader("Claim");
	  
	  
	  productUtility.clickOnLeftPanelTab("Buzz");
	  productUtility.validateDashBoardHeader("Buzz");
	  
	  
	
	  Thread.sleep(5000);
  }
}

