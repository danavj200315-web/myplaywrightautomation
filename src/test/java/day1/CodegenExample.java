package day1;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.*;


public class CodegenExample {
  public static void main(String[] args) {
    try (Playwright playwright = Playwright.create()) {
      Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
      BrowserContext context = browser.newContext();
      Page page = context.newPage();
      page.setDefaultTimeout(0);//setting timeout to perform playwright debuging by setting configure variable as PWDEBUG=1 or use page.pause()
      
      page.navigate("https://www.instagram.com/accounts/login/?hl=en");
      //page.pause();
      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Phone number, username, or")).click();
      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Phone number, username, or")).fill("mind.money.move");
      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password")).click();
      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password")).fill("abcdefa");
      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Show")).click();
      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Hide")).click();
      page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Sign up")).click();
      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Mobile Number or Email")).click();
      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Mobile Number or Email")).fill("9087465");
      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Full Name")).click();
      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Full Name")).fill("rwiugfds");
      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Username")).click();
      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Full Name")).fill("rwiugfdsufu");
      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Username")).fill("danav");
    }
  }
}