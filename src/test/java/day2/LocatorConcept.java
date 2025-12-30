package day2;

import java.util.List;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class LocatorConcept {

	public static void main(String[] args) {
		Playwright playwright = Playwright.create();
		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		BrowserContext bc = browser.newContext();
		Page page = bc.newPage();
//		Page p2 = bc.newPage();
		page.navigate("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=674893540034&hvpos=&hvnetw=g&hvrand=9673101198124691011&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9061907&hvtargid=kwd-64107830&hydadcr=14452_2316413&gad_source=1");
	//single element
		//we can use direct text selector 
		Locator amazonPay = page.locator("text =Mobiles");//here locator means actual webelement in webpage
		amazonPay.click();
		
	   page.navigate("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=674893540034&hvpos=&hvnetw=g&hvrand=9673101198124691011&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9061907&hvtargid=kwd-64107830&hydadcr=14452_2316413&gad_source=1");
	 //multiple element  
//		Locator contactSales= page.locator("text = Amazon Pay").first();
//     	contactSales.click();
//     	// to count total numbers
//     	Locator count = page.locator("text = Amazon Pay");
//     	System.out.println("total count of Amazon pay is:"+count.count());
	   Locator contactSales= page.locator("text = Amazon Pay");
	   System.out.println("total count is;"+contactSales.count());
    	contactSales.first().click();
//    	contactSales.last().click();
    	
    	page.navigate("https://www.orangehrm.com/en/30-day-free-trial");
    	//multiple elements
    	
    	Locator countrysize= page.locator("select#Form_getForm_Country option");
    	System.out.println(countrysize.count());
    	// to caputre
    	//1. by normal for loop
//    	for(int i=0;i<countrysize.count();i++)
//    	{
//    		 String text=countrysize.nth(i).textContent();
//    		 System.out.println(text);
//    	}
    	//2. for each loop
    	 List<String> list=countrysize.allTextContents();
//    	 for(String s:list)
//    	 {
//    		 System.out.println(s);
//    	 
//    	 }
    	 //3. by lambda
    	 list.forEach(ele -> System.out.println(ele));
	}
	
}
