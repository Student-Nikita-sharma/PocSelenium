package pages;

import comman.ProductUtility;
import comman.Sync;

public class AdminPage extends ProductUtility {

    // Apply LOCATORS  //

    String addButtonLoc = "//button[@type='button' and text()=' Add ']";
    String userRoleLoc = "(//div[text()='-- Select --' and @class='oxd-select-text-input'])[1]";
    String selectUserRoleLoc = "//div/span[text()='Admin']";

    String statusLoc = "//label[text()='Status']/../following-sibling::div//div[contains(@class, 'oxd-select-text')]";
    String selectStatusLoc = "//div[@role='option']//span[text()='Enabled']";

    String employeeNameLoc = "//input[@placeholder='Type for hints...']";
    String selectEmployeeLoc = "//div[@role='option'][3]";

    String usernameLoc = "//label[text()='Username']/ancestor::div[contains(@class,'oxd-input-group')]//input";
    String passwordLoc = "//input[@class='oxd-input oxd-input--active' and @type='password']";
    String confirmPasswordLoc = "(//input[@type='password'])[2]";

    String saveButtonLoc = "//button[text()=' Save ']";

    String usernameSearchLoc = "(//input[@class='oxd-input oxd-input--active'])[2]";
    String searchButtonLoc = "//button[text()=' Search ']";

    String editUserNameLocator = "(//button/i[@class='oxd-icon bi-pencil-fill'])[1]";
    String updateUserLocator = "(//input[@class='oxd-input oxd-input--active'])[2]";
    String editSaveButtonLocator = "//button[text()=' Save ' and @type='submit']";

    String deleteButtonLocator = "(//button/i[@class='oxd-icon bi-trash'])[1]";
    String confirmDeleteLocator = "(//button[@type='button'])[10]";

    // Sync object
    Sync sync = new Sync();


    //  METHODS  //

    // Add User
    public void clickOnAddButton() throws Exception {
       // sync.safeExplicitWaitByElementToBeClickable(addButtonLoc, 10);
    	Thread.sleep(2000);
        safeClick(addButtonLoc, "Click on Add Button");
    }

    public void clickOnUserRole() throws Exception {
     //   sync.safeExplicitWaitByElementToBeClickable(userRoleLoc, 10);
    	Thread.sleep(2000);
        safeClick(userRoleLoc, "User Role Dropdown");

        sync.safeExplicitWaitByElementToBeClickable(selectUserRoleLoc, 10);
        safeClick(selectUserRoleLoc, "Select Admin Role");
    }

    public void clickOnStatus() throws Exception {
       // sync.safeExplicitWaitByElementToBeClickable(statusLoc, 10);
    	Thread.sleep(2000);
        safeClick(statusLoc, "Click on Status");

        //sync.safeExplicitWaitByElementToBeClickable(selectStatusLoc, 10);
        Thread.sleep(2000);
        safeClick(selectStatusLoc, "Select Enabled Status");
    }

    public void enterEmployeeName(String eName) throws Exception {
        safeType(employeeNameLoc, eName, "Employee Name");
        Thread.sleep(2000);
     //   sync.safeExplicitWaitByElementToBeClickable(selectEmployeeLoc, 10);
        safeClick(selectEmployeeLoc, "Select Employee");
    }

    public void enterUserName(String userNameValue) throws Exception {
        safeType(usernameLoc, userNameValue, "Username");
    }

    public void enterUserPassword(String password) throws Exception {
        safeType(passwordLoc, password, "Password");
    }

    public void enterUserConfPassword(String cnPassword) throws Exception {
        safeType(confirmPasswordLoc, cnPassword, "Confirm Password");
    }

    public void clickOnSaveButton() throws Exception {
      //  sync.safeExplicitWaitByElementToBeClickable(saveButtonLoc, 10);
    	Thread.sleep(2000);
        clickOnButton("Save");
    }


    //  Search User 

    public void searchUserName(String searchUser) throws Exception {
        safeType(usernameSearchLoc, searchUser, "Search Username");
        Thread.sleep(2000);

      //  sync.safeExplicitWaitByElementToBeClickable(searchButtonLoc, 10);
        clickOnButton("Search");
    }


    //  Edit User 

    public void clickOnEditButton() throws Exception {
        sync.safeExplicitWaitByElementToBeClickable(editUserNameLocator, 10);
        safeClick(editUserNameLocator, "Click Edit");
    }

    public void updateUserName(String updatedName) throws Exception {
        safeType(updateUserLocator, updatedName, "Updated Username");

        sync.safeExplicitWaitByElementToBeClickable(editSaveButtonLocator, 10);
        safeClick(editSaveButtonLocator, "Save Updated Username");
    }


    // Delete User 

    public void deleteUserName() throws Exception {
       // sync.safeExplicitWaitByElementToBeClickable(deleteButtonLocator, 10);
    	Thread.sleep(2000);
        safeClick(deleteButtonLocator, "Click Delete");

        sync.safeExplicitWaitByElementToBeClickable(confirmDeleteLocator, 10);
        safeClick(confirmDeleteLocator, "Confirm Delete");
    }

}
