package comman;

import org.openqa.selenium.WebDriver;


public class ProductUtility  extends SafeAction{
	WebDriver driver;
	
	public ProductUtility() {
		this.driver=BaseSetUp.driver;
	}


	public void clickOnButton(String buttonName) throws Exception
	{
		String locator="//button[text()=' "+buttonName+" ']";
		safeClick(locator,buttonName);
		Thread.sleep(2000);
		
	}

	//----------- Click for left panel ---------->>>>>>
	
	public void clickOnLeftPanelTab(String tabName) throws Exception
	{
		//String tabLocator="//span[text()='"+tabName+"']";
		//safeClick(tabLocator," left panel tab::"+ tabName);
		String tabLocator="//span[text()='"+tabName+"']";
		safeClick(tabLocator," left panel tab::"+ tabName);
		Thread.sleep(2000);
		
		System.out.println("Click on "   +tabName+"Successfully");
		
	}
// ---------------   VALIDATE DASHBOARD  ------------------>>>>>>>>>
	public void validateDashBoardHeader(String dbName) {
		String dbheaderLocator="//span[text()='"+dbName+"']";
		boolean flag=safeIsDisplay(dbheaderLocator);
		
		if (flag) {
			System.out.println(dbName+" validate sucessfully.");
	}
		else {
			System.out.println(dbName+ " not validate yet.");
		}
	}


	
}
