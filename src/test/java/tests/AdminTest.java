package tests;

import org.testng.annotations.Test;

import comman.AutomaticGenerate;
import comman.BaseSetUp;
import comman.ProductUtility;
import pages.AdminPage;

public class AdminTest extends BaseSetUp {

    @Test(priority = 1,groups= {"sanity","smoke"})
    public void verifyAdminAddUserFunctionality() throws Exception {
        AdminPage adminPage = new AdminPage();
        ProductUtility productUtility = new ProductUtility();

        productUtility.clickOnLeftPanelTab("Admin");
        productUtility.clickOnButton("Add");
        adminPage.clickOnUserRole();
        adminPage.clickOnStatus();
        adminPage.enterEmployeeName("t");
        adminPage.enterUserName(AutomaticGenerate.rendomString());
        adminPage.enterUserPassword("Neeha@1234");
        adminPage.enterUserConfPassword("Neeha@1234");
        adminPage.clickOnSaveButton();
    }
    
    @Test(priority = 2,enabled=true,groups= {"sanity"})
    public void searchAndUpdateUser() throws Exception {
        AdminPage adminPage = new AdminPage();

        adminPage.searchUserName("aisha");
        adminPage.clickOnEditButton();
        adminPage.updateUserName("aisha"); 
    }

    @Test(priority = 3,enabled=true)
    public void deleteUser() throws Exception {
        AdminPage adminPage = new AdminPage();

        adminPage.deleteUserName();
    }
    
}
