package Testcases;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class FirstTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try ( Playwright playwright= Playwright.create()){
			Browser b = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
			Page page = b.newPage();
			page.navigate("https://www.ottplay.com/");
			System.out.println("Page title is" +page.title());
			b.close();
		}
	}

}
