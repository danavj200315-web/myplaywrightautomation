package day3;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class TextSelector {
	public static void main(String[] args) {
		Playwright playwright = Playwright.create();
		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		
		// text locators
		Page page= browser.newPage();
		page.navigate("https://www.orangehrm.com/en/30-day-free-trial");
////		page.locator("text=E-Books").click();
//		Locator links= page.locator("text=Privacy Policy");
//		System.out.println(links.count());
//		for(int i=0;i<links.count();i++)
//		{
////			System.out.println(links.nth(i).textContent());
//			String text =links.nth(i).textContent();
//			if(text.contains("Service Privacy Policy"))
//			{
//				links.nth(i).click();
//				break;
//			}
//		}
		//with help of tag also we can find text
		 String header=page.locator(" h3:has-text('Start Your')").textContent();
		 System.out.println(header);
		 //or we can use parent child concept also
//		 String header=page.locator("div.form-main-menu h3:has-text('Start Your')").textContent();
//		 System.out.println(header);
		 String pagehead=page.locator("'The World's Most Flexible'").textContent();//similar to page.locator("text=The World's Most Flexible "),instead of this we can use like this directly
		 System.out.println(pagehead);
		 //if there is multiple same text then we can go tag name along with text also we can use parent child tags for accurate
		page.locator("button:has-text('Contact Sales')").click();
//		page.locator("//a[@href='/en/contact-sales']").click();
		
				
	}

}
