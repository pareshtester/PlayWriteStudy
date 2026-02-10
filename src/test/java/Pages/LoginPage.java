package Pages;

import static org.testng.Assert.assertEquals;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class LoginPage {
	private Page page;
	/*
	 * private final String
	 * profileIcon="getByRole(AriaRole.IMG, new Page.GetByRoleOptions().setName(\"profile icon\"))"
	 * ; private final String loginLink="getByText(\"Login/Register\")";
	 * 
	 * private final String
	 * continueClick="getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(\"Continue\"))"
	 * ; private final String usernameTextBox="locator(\"#phoneEmail\")"; private
	 * final String passwordTextBox="locator(\"#upass\")"; private final String
	 * submitButton="getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(\"Continue\"))"
	 * ; private final String
	 * whoIsWatchingConfirmation="getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName(\"Who's watching?\")))"
	 * ;
	 */
	
	 
	private final Locator profileIcon;
	private final Locator loginLink;
	private final Locator continueClick;
	private final Locator usernameTextBox;
	private final Locator passwordTextBox;
	private final Locator submitCTA;
	
	
	
	//constructor
	public LoginPage(Page page)
	{
		this.page= page;
		this.profileIcon = page.getByRole(AriaRole.IMG, new Page.GetByRoleOptions().setName("profile icon"));
		this.loginLink = page.getByText("Login/Register");
		this.continueClick = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Continue"));
		this.usernameTextBox =page.locator("#phoneEmail");
		this.passwordTextBox = page.locator("#upass");
		this.submitCTA = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Continue"));
		
			
	}
	
	/*
	 * public void addUsername() { page.fill(usernameTextBox, ""); }
	 * 
	 * public void addPassowrd() { page.fill(passwordTextBox, ""); }
	 */
	
	public void submitForm(String username, String pass) {
		
		/*
		 * //page.click(profileIcon); page.locator(profileIcon).click();
		 * page.locator(loginLink).click();
		 * 
		 * //page.click(loginLink); //page.click(usernameTextBox);
		 * page.locator(usernameTextBox).click();
		 * 
		 * 
		 * //page.fill(usernameTextBox, "8698294937");
		 * page.locator(submitButton).fill(username);
		 * page.locator(usernameTextBox).press( "Enter"); //page.press(usernameTextBox,
		 * "Enter"); page.locator(continueClick).click(); //page.click(continueClick);
		 * page.locator(passwordTextBox).click(); //page.click(passwordTextBox);
		 * page.locator(passwordTextBox).fill(pass); //page.fill(passwordTextBox,
		 * "Ottplay@123"); page.locator(passwordTextBox).press("Enter");
		 * //page.press(passwordTextBox, "Enter"); page.locator(submitButton).click();
		 * //page.click(submitButton);
		 */		
		
		profileIcon.click();
		loginLink.click();
		usernameTextBox.click();
		usernameTextBox.fill(username);
		usernameTextBox.press("Enter");
		continueClick.click();
		
		passwordTextBox.click();
		passwordTextBox.fill(pass);
		passwordTextBox.press("Enter");
		submitCTA.click();
		
		
		
		
		
	}

}
