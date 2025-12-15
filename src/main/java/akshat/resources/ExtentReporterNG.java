package akshat.resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNG {

	public static ExtentReports getReportObject() {
		String path = System.getProperty("user.dir")+"//reports//index.html";
		ExtentSparkReporter reporter = new ExtentSparkReporter(path);
		reporter.config().setReportName("Automation Test Results");
		reporter.config().setDocumentTitle("Test Report");
		
		ExtentReports ext = new ExtentReports();
		ext.attachReporter(reporter);
		ext.setSystemInfo("Tester", "Akshat");
		
		return ext;
	}
}
