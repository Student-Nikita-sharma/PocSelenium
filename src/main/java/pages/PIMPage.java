package pages;

import org.openqa.selenium.Keys;

import comman.ProductUtility;
import comman.SafeAction;

public class PIMPage extends SafeAction {

    //--------Employee Information Locators---------///

	String firstNameLoc = "//input[@name='firstName' and@placeholder='First Name']";
	String middelNaLoc = "//input[@name='middleName']";
	String lastNameLoc = "//input[@name='lastName' and @placeholder='Last Name']";
	String EMPIDLoc = "(//input[@class='oxd-input oxd-input--active'])[2]";
	
	 //-------- Personal Details PIM Tab Locators----
	 String otherIdLoc ="(//input[@class='oxd-input oxd-input--active'])[3]";
	 
	 //=========...........-------
	 String employeeListLoc ="//li/a[text()='Employee List']";
	 
	 String searchEMPLoc = "(//input[@placeholder='Type for hints...'])[1]";
	 
	 //---------update user details ----------
	 String editbtnLoc = "(//i[@class='oxd-icon bi-pencil-fill'])[1]";
	 String firstNameLo ="//input[@name='firstName'and @placeholder='First Name']";
	 
	 //---------delete user ----------
	String deletebtnLoc= "(//button[@class='oxd-icon-button oxd-table-cell-action-space'])[2]";
	String deleteIconloc="//button[text()=' Yes, Delete ']";

	public void ClickOnAddButton() throws Exception {
		ProductUtility productUtility = new ProductUtility();
		productUtility.clickOnButton("Add");
	}

	public void enterFirtName(String firstNameValues) throws Exception {

		safeType(firstNameLoc, firstNameValues, "Employee First Name");
	}

	public void enterMiddelName(String middelNameValues) throws Exception {

		safeType(middelNaLoc, middelNameValues, "Employee Midedel Name");
	}

	public void enterLastName(String lastlNameValues) throws Exception {

		safeType(lastNameLoc, lastlNameValues, "Employee ID");
	}

	public void enterEmployeeID(String EMPIDValues) throws Exception {

		safeType(EMPIDLoc, EMPIDValues, "Employee last Name");
	}

	public void clickOnSaveButton() throws Exception {
		ProductUtility productUtility = new ProductUtility();
		productUtility.clickOnButton("Save");
		Thread.sleep(1000);
	}
	
	
	//--------- personal detail ---------
	public void enterOtherId(String otherIdValue) throws Exception {

		safeType(otherIdLoc, otherIdValue, " enter other id number");
	}
	public void clickOnSaveButton2() throws Exception {
		ProductUtility productUtility = new ProductUtility();
		productUtility.clickOnButton("Save");
		Thread.sleep(5000);
	}
	
	
	
	public void searchEmpToUpdate(String SearchNameValue) throws Exception {
		//a[text()='Employee List']
		safeClick(employeeListLoc,"click emp list ");
		safeClick(searchEMPLoc,"click    pim");
		Thread.sleep(1000);
		safeType(searchEMPLoc,SearchNameValue,"search EMP ");
		ProductUtility productUtility = new ProductUtility();
		productUtility.clickOnButton("Search");
		//Thread.sleep(5000);
		
	}
	
	//--------- Update user Detailes ------//
	
	
	public void clickOnEditButton() throws Exception {
		safeClick(editbtnLoc, "edit method ");
		Thread.sleep(2000);
		System.out.println("pass here");
	}
	
	public void changeFirstName() throws Exception {
		safeType(firstNameLoc, Keys.chord(Keys.CONTROL,"a"), " enter other id number");
		Thread.sleep(2000);
		safeType(firstNameLoc, Keys.chord(Keys.DELETE), " enter other id number");
		safeType(firstNameLoc, "Shiv", "Employee First Name");
		
		
	}	
	public void SearchEmployeeAndDelete() throws Exception {
		ProductUtility productUtility = new ProductUtility();
		safeClick(employeeListLoc,"click emp list ");
		safeType(searchEMPLoc,"Shiv","search EMP ");
		productUtility.clickOnButton("Search");
		safeClick(deletebtnLoc,"click emp list ");
		safeClick(deleteIconloc,"click emp list ");
		
	}
	
}
