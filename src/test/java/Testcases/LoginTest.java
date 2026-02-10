package Testcases;

import org.testng.annotations.Test;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import Pages.LoginPage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import baseCases.BaseTest;

public class LoginTest extends BaseTest {
	@Test
	  public void test() {
			/*
			 * page.navigate("https://www.ottplay.com/"); page.getByRole(AriaRole.IMG, new
			 * Page.GetByRoleOptions().setName("profile icon")).click();
			 * page.getByText("Login/Register").click();
			 * page.locator("#phoneEmail").click();
			 * page.locator("#phoneEmail").fill("8698294937");
			 * page.locator("#phoneEmail").press("Enter"); page.getByRole(AriaRole.BUTTON,
			 * new Page.GetByRoleOptions().setName("Continue")).click();
			 * page.locator("#upass").click(); page.locator("#upass").fill("Ottplay@123");
			 * page.locator("#upass").press("Enter"); page.getByRole(AriaRole.BUTTON, new
			 * Page.GetByRoleOptions().setName("Continue")).click();
			 * assertThat(page.getByRole(AriaRole.HEADING, new
			 * Page.GetByRoleOptions().setName("Who's watching?"))).isVisible();
			 */
	    test.info("Login test results");
		page.navigate("https://www.ottplay.com/");
		LoginPage lp = new LoginPage(page);
		lp.submitForm("8779906355", "Ottplay@1235");
		assertThat(page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Who's watching?"))).isVisible();
		test.info("Test completed");
		
		
	  }

}
