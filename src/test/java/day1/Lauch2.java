package day1;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class Lauch2 {
	public static void main(String[] args) {
		Playwright playwright = Playwright.create();
		Browser browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		Page page =browser.newPage();
		page.navigate("https://www.amazon.com");
		String title1=page.title();
		System.out.println(title1);
		System.out.println("url:"+page.url());
		browser.close();
		playwright.close();
		
		
		
		
	}

}
