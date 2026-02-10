package baseCases;

import java.lang.reflect.Method;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import utility.ExtentReportManager;
import utility.screenShotUtil;

public class BaseTest {
	
	protected BrowserContext context;
	protected Playwright playwright;
	protected Browser browser;
	protected Page page;
	protected ExtentReports extent;
	protected ExtentTest test;
	
	
	@BeforeMethod
	public void setUp(Method method)
	{
	//Reporting
		extent = ExtentReportManager.getExtentInstance();
		test = extent.createTest(method.getName());
		
	//playwrite setup
	 playwright = Playwright.create();
	 browser= playwright.chromium().launch(new  BrowserType.LaunchOptions().setHeadless(false));
	 context = browser.newContext();   // 🔑 important
     page = context.newPage();
 }
	 	
		
	
	
	
	@AfterMethod
	public void tearDown(ITestResult result)
	{
		//REporting
		if(result.getStatus()== ITestResult.FAILURE)
		{
			test.fail(result.getThrowable());
			
			//screenshot
			String screenshotPath = screenShotUtil.takeScreenshot(page, result.getName());
			String finalPath= System.getProperty("user.dir")+"/"+screenshotPath;
			test.addScreenCaptureFromPath(finalPath, "Screenshot");
		}
		else if(result.getStatus() == ITestResult.SUCCESS)
		{
			test.pass("Test Passed");
			
		}else if(result.getStatus() == ITestResult.SKIP)
		{
			test.skip("Test Skipped");
		}
		extent.flush();
		
		if(browser != null) browser.close();
		if(playwright != null) playwright.close();
			
			
		
	}

}
