package pages;

import org.openqa.selenium.JavascriptExecutor;

import comman.ProductUtility;
import comman.SafeAction;

public class TimePage extends SafeAction {

    String firstNameLoc = "//input[@name='firstName']";
    String projectInfoDropdownLoc = "//span[normalize-space(text())='Project Info']/i";  
    String addButtonLoc = "//button[@class='oxd-button oxd-button--medium oxd-button--secondary']";
    String addProjectNameLoc = "(//input[@class='oxd-input oxd-input--active'])[2]";
    String textDescriptionLoc = "//textarea[@placeholder='Type description here']";
    
    String saveButtonLoc = "//button[@class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space']";
    
    
    

    ProductUtility productUtility;

    public TimePage() {
        super();  // SafeAction constructor call
        productUtility = new ProductUtility();
    }

    public void enterProjectInfoDropdownSelect(String optionName) throws Exception {
        // click on dropdown
        safeClick(projectInfoDropdownLoc, "Click on Project Info Dropdown");
        System.out.println(" Clicked on Project Info Dropdown");

        // select dynamic option (like Customers or Projects)
        String dynamicOption = "//a[normalize-space(text())='" + optionName + "']";
        safeClick(dynamicOption, "Select " + optionName + " from dropdown");
        System.out.println(" Selected: " + optionName);
    }

    public void ClickOnAddButton() throws Exception {
        safeClick(addButtonLoc, "Click Add Button");
        System.out.println(" Add button clicked successfully");
    }

    public void enterAddcustomerName(String enterName) throws Exception {
        safeType(addProjectNameLoc, enterName, "Add project Name");
        System.out.println(" Project name entered: " + enterName);
    }
    public void enterAddCustomerDescription(String description) throws Exception {
        safeType(textDescriptionLoc, description, "Add project description");
        System.out.println("✅ Project Description entered: " + description);
    }
   public void clickOnSaveButton() throws Exception {
	   safeClick(saveButtonLoc,"Click on Save Button");
	   System.out.println("Save Button click successfully ");
	   

   }
    
   
   
    
    
    
    
    
}
