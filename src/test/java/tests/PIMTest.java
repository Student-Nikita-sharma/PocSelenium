package tests;

import org.testng.annotations.Test;

import comman.BaseSetUp;
import comman.ProductUtility;
import pages.PIMPage;

public class PIMTest extends BaseSetUp{
	
	
	@Test
	 public void verifyPimTabaddUserFunctionality() throws Exception {
		 ProductUtility productUtility = new ProductUtility();
		 PIMPage pIMPage = new PIMPage();
		 productUtility.clickOnLeftPanelTab("PIM");
		 pIMPage.ClickOnAddButton();
		 pIMPage.enterFirtName("pojaa");
		 pIMPage.enterMiddelName("kumari");
		 pIMPage.enterLastName("Sharma");
		 pIMPage.enterEmployeeID("15");
		 pIMPage.clickOnSaveButton();
		 pIMPage.enterOtherId("8530");
		 pIMPage.clickOnSaveButton();
		 Thread.sleep(5000);
		 pIMPage.searchEmpToUpdate("poojaa");
		 pIMPage.clickOnEditButton();
		 pIMPage.changeFirstName();
		 pIMPage.clickOnSaveButton();
		 pIMPage.SearchEmployeeAndDelete();
	 }
	
}
