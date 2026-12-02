package com.pages;

import java.util.regex.Pattern;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class PlaywrightManager_1 
{
	public static void main(String[] args) 
	{
		/*
		Playwright playwright = Playwright.create();
		BrowserType browserType = playwright.chromium();
		Browser browser = browserType.launch();
		Page page = browser.newPage();
		page.navigate("http://example.com");
		browser.close(); 
		*/
		
		/*
		Playwright playwright = Playwright.create();
		BrowserType browserType = playwright.chromium();
		Browser browser = browserType.launch();
		BrowserContext browserContext = browser.newContext();
		Page page = browserContext.newPage();
		page.navigate("http://example.com");
		browser.close();
		*/
		
		/*
		Playwright playwright = Playwright.create();
            
		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
        	.setHeadless(false)  // Set headless to false
			.setArgs(Arrays.asList("--start-maximized")));
                
        BrowserContext context = browser.newContext(new Browser.NewContextOptions()
        	.setViewportSize(null));
            
		Page page = context.newPage();
        page.navigate("https://example.com"); 
		*/
		
		try (Playwright playwright = Playwright.create()) 
		{
			Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
			Page page = browser.newPage();
			page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
			page.waitForTimeout(3000);
			System.out.println("Title: " + page.title());
			PlaywrightAssertions.assertThat(page).hasTitle(Pattern.compile("OrangeHRM"));
		}
		catch (Exception e) 
        {
            e.printStackTrace();
        }
	}
}
