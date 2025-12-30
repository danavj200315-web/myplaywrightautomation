package day1;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class ToLaunchSpecifBrowser {
	public static void main(String[] args) {
		Playwright playwright =Playwright.create();
		LaunchOptions lc =new LaunchOptions();
		lc.setChannel("chrome");//to lauch chrome browser
		lc.setHeadless(false);
		Browser browser=playwright.chromium().launch(lc);
		Page page = browser.newPage();
		page.navigate("https://www.amazon.com");
		browser.close();
		//to launch edge browser in headless mode
		Browser browser1=playwright.chromium().launch(new LaunchOptions().setChannel("msedge").setHeadless(false));
		Page page1 = browser1.newPage();
		page1.navigate("https://www.amazon.com");
		browser1.close();
		//to launch firefox
		Browser browser2 = playwright.firefox().launch(new LaunchOptions().setHeadless(false));
		browser2.newPage();
		browser2.close();
		// to launch webkit
		Browser browser3 = playwright.webkit().launch(new LaunchOptions().setHeadless(false));
		browser3.newPage().navigate("https://www.amazon.com");
		
		
		
		
	}

}
