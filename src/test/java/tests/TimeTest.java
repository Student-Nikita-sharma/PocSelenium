package tests;

import org.testng.annotations.Test;
import comman.BaseSetUp;
import comman.ProductUtility;
import pages.TimePage;

public class TimeTest extends BaseSetUp {

    @Test
    public void verifyTimeAddProjectFlow() throws Exception {

        ProductUtility productUtility = new ProductUtility();
        TimePage timePage = new TimePage();

        productUtility.clickOnLeftPanelTab("Time");
        Thread.sleep(3000);

        timePage.enterProjectInfoDropdownSelect("Customers");
        timePage.ClickOnAddButton();
        timePage.enterAddcustomerName("Pooja");
        timePage.enterAddCustomerDescription("Project is ");
        timePage.clickOnSaveButton();
        
        
    }
}
