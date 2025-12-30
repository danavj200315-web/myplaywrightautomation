package day1;

import com.microsoft.playwright.*;
	import com.microsoft.playwright.options.*;
	import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import java.nio.file.Paths;
import java.util.*;
	public class TraceViewerExample {
	
	  public static void main(String[] args) {
	    try (Playwright playwright = Playwright.create()) {
	      Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
	        .setHeadless(false));
	      BrowserContext context = browser.newContext();
	   // Start tracing before creating / navigating a page.
	      context.tracing().start(new Tracing.StartOptions()
	        .setScreenshots(true)
	        .setSnapshots(true)
	        .setSources(true));
	      Page page = context.newPage();
	      page.navigate("https://www.instagram.com/accounts/login/?hl=en");
	      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Mobile number, username or")).fill("danavj");
	      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password")).click();
	      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password")).fill("dana");
	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Show password")).click();
	      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password")).click();
	      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password")).fill("abcdsfewfw");
	      page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Create new account")).click();
	      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Mobile number or email Mobile")).click();
	      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Mobile number or email Mobile")).fill("85734784398u3");
	      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password Password")).click();
	      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password Password")).fill("3456634wfgoerhg");
	      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Name Full name")).click();
	      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Name Full name")).fill("danadsfgoidgd");
	      page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Username")).click();
	      page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Username")).fill("anadfnfio");
	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Back")).click();

	   // Stop tracing and export it into a zip archive.
	   context.tracing().stop(new Tracing.StopOptions()
	     .setPath(Paths.get("trace.zip")));
	    }
	  }
	}

