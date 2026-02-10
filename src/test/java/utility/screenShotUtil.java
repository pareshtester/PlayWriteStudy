package utility;

import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.microsoft.playwright.Page;

public class screenShotUtil {

	
	public static String takeScreenshot(Page page, String testName)
	{
		String timeSatsmp = new SimpleDateFormat("yymmdd_HHss").format(new Date());
		String path = "test-outpit/screenshots"+ testName+ timeSatsmp+".png";
		/*
		 * String systemPath= System.getProperty("user.dir"); String finalPath=
		 * systemPath+"/"+path;
		 */
		page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(path)).setFullPage(true));
		return path;
		
	}
}
