package comman;


import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtendsReports {
	public static void main(String[] args) {

		ExtentSparkReporter extentSparkReport = new ExtentSparkReporter("TestReport.html");
		extentSparkReport.config().setTheme(Theme.DARK);
		extentSparkReport.config().setDocumentTitle("Automation test Report");
		extentSparkReport.config().setReportName("Orange HRM Report");
		
		ExtentReports extentReports = new ExtentReports();
		extentReports.attachReporter(extentSparkReport);
		extentReports.flush();
	}
	
}
