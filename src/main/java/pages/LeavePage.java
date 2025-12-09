package pages;

import org.openqa.selenium.Keys;

import comman.ProductUtility;
import comman.SafeAction;

public class LeavePage extends SafeAction{

	
	//----------Assign Leave Locators ---------
	 String assignLeaveLoc ="//a[text()='Assign Leave']";
	 String employeeNameLoc ="//div/input[@placeholder='Type for hints...']";
	 String selectEMPLoc = "(//div[@role='option'])[3]";
	 String leaveTypeLoc ="//div[@class='oxd-select-text--after']";
	 String selectLeaveType = "(//div[@role='option'])[4]";
	 String fromDateLoc = "(//input[@class='oxd-input oxd-input--active' and @placeholder='yyyy-dd-mm'])[1]";
	 String toDateLoc = "/html/body/div/div[1]/div[2]/div[2]/div/div/form/div[3]/div/div[2]/div/div[2]/div/div/input";
	 String commentsLoc ="//textarea[@class='oxd-textarea oxd-textarea--active oxd-textarea--resize-vertical']";
	 
	 
	 
	 
	 //--------Enter Employee Leave  Details-------
	 public void clickOnAssignLeave() throws Exception {

			safeClick(assignLeaveLoc,"Assign Leave Icon");
		}
	 
	 
	 public void enterEmployeeName(String employeeNameValues) throws Exception {

			safeType(employeeNameLoc, employeeNameValues, "Employee  Name");
			safeClick(selectEMPLoc,"employee name List");
			Thread.sleep(1000);
			safeGetTextValue(employeeNameLoc,"Empolyee Name ::");
			
		}
	 
	 public void enterLeaveType() throws Exception {
		 safeClick(leaveTypeLoc,"leave List");
		 safeClick(selectLeaveType,"select leave List");
		
		}
	 
	 public void enterLeaveDate(String startDate) throws Exception {

			safeType(fromDateLoc, startDate, "enter first date ");
		}
	 
	 public void enterEndDate( ) throws Exception {
		 safeType(toDateLoc, Keys.chord(Keys.CONTROL,"a"), " clear all details");
			Thread.sleep(2000);
			safeType(toDateLoc, Keys.chord(Keys.DELETE), " completed");

			safeType(toDateLoc, "2025-12-12", "enter first date ");
		}
	 
	 
	 public void enterComment(String commentDescriptiond) throws Exception {

			safeType(commentsLoc, commentDescriptiond, "enter Comment Descriptions ");
		}
	 
	 public void clickOnAssignButton () throws Exception {

		 ProductUtility productUtility = new ProductUtility();
		 productUtility.clickOnButton("Assign");
		}
	 public void clickOkButton() throws Exception {

		 ProductUtility productUtility = new ProductUtility();
		 productUtility.clickOnButton("Ok");
		}
}