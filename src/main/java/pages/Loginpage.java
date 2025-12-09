//package pages;
//
//import comman.ProductUtility;
//
//public class Loginpage extends ProductUtility {
//
//    public Loginpage() {
//        super(); // ProductUtility constructor → SafeAction constructor → driver initialized
//    }
//
//    String usernameLocator = "//input[@name='username']";
//    String passwordLocator = "//input[@name='password']";
//    String loginBtnLocator  = "//button[@type='submit']";
//
//    public void enterUserName(String userNameValue) throws Exception {
//        safeType(usernameLocator, userNameValue, "Username");
//    }
//
//    public void enterPassword(String passwordValue) throws Exception {
//        safeType(passwordLocator, passwordValue, "Password");
//    }
//
//    public void clickOnLogin() throws Exception {
//        safeClick(loginBtnLocator, "Login Button");
//    }
//}







package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import comman.BaseSetUp;
import comman.ConfigManager;
import comman.ProductUtility;
import comman.SafeAction;
public class Loginpage extends ProductUtility {
    // if BasePage has errors or not compiled → hierarchy inconsistent

//public class Loginpage extends  {
	WebDriver driver;
	public Loginpage() {
		this.driver=BaseSetUp.driver;
	}
	
	
	

	String usernameLocator = "//input[@name='username' and  @placeholder='Username']";
	String passwordLocator = "//input[@name='password' and  @placeholder='Password']";
//	String loginBtnLocator ="//button[text()=' Login ']";




	public void enterUserName(String userNameValue) throws Exception {

		safeExplicitWaitByAllVisibilityOfAllElement(usernameLocator, 10);

		//safeType(usernameLocator, userNameValue, "Login user Name");
Thread.sleep(2000);
		driver.findElement(By.xpath(usernameLocator)).sendKeys(userNameValue);
		//safeType(usernameLocator, ConfigManager.readConfigFile("USERNAME"), "Login user Name");
	}
	
	
	public void enterPassword(String passwordValue) throws Exception {
		//  safeExplicitWaitByAllVisibilityOfAllElement(passwordLocator, 10);
		
	//	safeType(passwordLocator, passwordValue, "Password ");
		driver.findElement(By.xpath(passwordLocator)).sendKeys(passwordValue);
		Thread.sleep(2000);
		
	}
	
	
	public void clickOnLogin() throws Exception
	{
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		
	}
}



