package comman;

import java.io.File;
import java.lang.reflect.Method;
import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;     // ✅ Correct logger import

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.io.FileHandler;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import comman.ConfigManager;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import pages.Loginpage;

public class BaseSetUp {

	public static WebDriver driver;
	static ExtentTest extentTest;
	ExtentReports extentReports;
	

	// ---------------- Logger (Correct & Clean) -----------------
	private static final Logger logger = LogManager.getLogger(BaseSetUp.class);

	@BeforeSuite
	public void openBrowser() throws Exception {

		logger.info("===== Test Execution Started =====");

		String value = ConfigManager.readConfigFile("BROWSER");
		logger.info("Browser selected from config: {}", value);
		driver =new ChromeDriver();
/*
		switch (value) {

		case "chrome": {

			if (ConfigManager.readConfigFile("HEADLESSMODE").equalsIgnoreCase("GUI")) {

				ChromeOptions chromeoption = new ChromeOptions();
				chromeoption.addArguments("--headless");
				driver = new ChromeDriver(chromeoption);

				logger.info("Chrome launched in Headless Mode");

			} else {
				driver = new ChromeDriver();
				logger.info("Chrome launched with UI Mode");
			}
			break;
		}

		case "Firefox": {
			driver = new FirefoxDriver();
			logger.info("Firefox Browser launched successfully");
			break;
		}

		default:
			logger.error("Invalid Browser Name in Config: {}", value);
			throw new Exception("Invalid Browser Name");
		} 
		*/

		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		logger.info("URL launched successfully");

		Thread.sleep(2000);

		// ---------------- Login Page -----------------
		Loginpage loginPage = new Loginpage();
		loginPage.enterUserName(ConfigManager.readConfigFile("USERNAME"));
		loginPage.enterPassword(ConfigManager.readConfigFile("PASSWORD"));
		loginPage.clickOnLogin();

		logger.info("User logged in successfully");

		// ---------------- Extent Report Setup -----------------
		ExtentSparkReporter extentSparkReport = new ExtentSparkReporter("TestReport.html");
		extentSparkReport.config().setTheme(Theme.DARK);
		extentSparkReport.config().setDocumentTitle("Automation Test Report");
		extentSparkReport.config().setReportName("Orange HRM Report");

		extentReports = new ExtentReports();
		extentReports.attachReporter(extentSparkReport);

		extentReports.setSystemInfo("ENV", "PROD");
		extentReports.setSystemInfo("SUITE", "Sanity");
		extentReports.setSystemInfo("QA Name", "MAP");

		logger.info("Extent Report initialized successfully");
	}

	@BeforeMethod
	public void bm(Method method) {
		extentTest = extentReports.createTest(method.getName());
		logger.info("===== Starting Test: {} =====", method.getName());
	}

	@AfterMethod
	public void afterTest(Method method) throws Exception {

		logger.info("Capturing screenshot for test: {}", method.getName());

		String screenShotName = method.getName();

		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
		File src = takesScreenshot.getScreenshotAs(OutputType.FILE);

		File des = new File(screenShotName + ".png");
		FileHandler.copy(src, des);

		extentTest.info("Final Screenshot of the Test",
				MediaEntityBuilder.createScreenCaptureFromPath(screenShotName + ".png").build());

		logger.info("Screenshot saved: {}.png", screenShotName);
	}

	@AfterSuite
	public void closebrowser() {

		driver.quit();
		logger.info("Browser closed successfully");

		extentReports.flush();
		logger.info("Extent Report generated successfully");

		logger.info("===== Test Execution Finished =====");
	}

	// UNUSED Framework Logging Methods
	
		public static void infoLog(String step) { extentTest.info(step); }
		public static void warningLog(String step) { extentTest.warning(step); }
		public static void failLog(String step) { extentTest.fail(step); }
		public static void passLog(String step) { extentTest.pass(step); }
	
}
