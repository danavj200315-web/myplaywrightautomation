package day1;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class LaunchBrowser {

	public static void main(String[] args) {
	Playwright playwright = Playwright.create();
	 Browser browser= playwright.chromium().launch(new LaunchOptions().setHeadless(false).setSlowMo(2000));
	 Page page = browser.newPage();
	 page.navigate("https://www.instagram.com/accounts/login/?hl=en");
	 page.locator("//input[@name='username']").type("mind.money.move");
	 page.locator("//input[@name='password']").type("abcde235");
	 page.getByText("Log in", new Page.GetByTextOptions().setExact(true)).click();
//	 page.close();
//	 browser.close();

	}

}
