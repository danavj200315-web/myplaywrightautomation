package day1;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class BrowserContextExample {
	public static void main(String[] args) {
		Playwright playwright = Playwright.create();
		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		BrowserContext brc1= browser.newContext();//always browser context create new incognito browser
		Page p1=brc1.newPage();
		p1.navigate("https://www.amazon.com");
		p1.fill("#twotabsearchtextbox", "phone");
		System.out.println(p1.title());
		
		//again opening new window(not tab) in same chromium browser
		BrowserContext brc2= browser.newContext();
		Page p2=brc2.newPage();
		p2.navigate("https://www.amazon.com");
	    Page p3= brc2.newPage();
	    p3.navigate("https://www.instagram.com");
	    p3.close();
//	    browser.close();
	    //new browsercontext that is new window from same browser instance
	    BrowserContext brc3= browser.newContext();
		Page p4=brc3.newPage();
		p4.navigate("https://www.amazon.com");
		brc2.close();
		brc3.close();
	   
	    
		
		
		
	}

}
