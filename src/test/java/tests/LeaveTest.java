package tests;

import org.testng.annotations.Test;

import comman.BaseSetUp;
import comman.ProductUtility;
import pages.LeavePage;

public class LeaveTest extends BaseSetUp {

	@Test
	public void verifyLeaveFun() throws Exception {
		ProductUtility productUtility = new ProductUtility();
		LeavePage leavePage = new LeavePage();

		productUtility.clickOnLeftPanelTab("Leave");
		leavePage.clickOnAssignLeave();

		leavePage.enterEmployeeName("l");
		leavePage.enterLeaveType();
		leavePage.enterLeaveDate("2025-11-11");
		Thread.sleep(2000);

		leavePage.enterEndDate();
		leavePage.enterComment("Cloudwapp");
		leavePage.clickOnAssignButton();
		leavePage.clickOkButton();

	}
}
