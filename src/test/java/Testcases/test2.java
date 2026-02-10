package Testcases;

import java.util.regex.Pattern;

import org.testng.annotations.Test;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import com.microsoft.playwright.options.AriaRole;

import baseCases.BaseTest;



public class test2 extends BaseTest {
	 @Test
	  public void test() {
		 test.info("Navigation to login page");
	    page.navigate("https://www.ottplay.com/");
	    page.locator("#navBar a").filter(new Locator.FilterOptions().setHasText(Pattern.compile("^Sports$"))).click();
	    page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Live & Highlights")).click();
	    page.locator(".jsx-c19834b4605afbc3 > li:nth-child(7) > a").click();
	    page.getByText("Unlock Now").click();
	    test.info("Login test results");
	  }
	

}
