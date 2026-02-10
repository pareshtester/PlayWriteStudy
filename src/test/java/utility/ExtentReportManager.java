package utility;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.ExtentSparkReporterConfig;

public class ExtentReportManager {
	
	private static ExtentReports extent;
	
	 public static ExtentReports getExtentInstance()
	 {
		 if(extent==null)
		 {
			 ExtentSparkReporter reporter = new ExtentSparkReporter("test-output//extentreport.html");
			 extent = new ExtentReports();
			 extent.attachReporter(reporter);
		 }
		 return extent;
	 }

}
