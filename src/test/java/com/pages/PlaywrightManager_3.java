package com.pages;

import java.util.regex.Pattern;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class PlaywrightManager_3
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
        	// Launch the browser (Chromium, Firefox, or WebKit) and setHeadless(false) opens the actual browser UI so you can see it working
            Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(2000));

            try
            {
            	// Create a new Browser Context (acts like a fresh Incognito/Private window)
                BrowserContext context = browser.newContext();
                
                // Creates a new page in the browser context. (a tab in the browser)
                Page page = context.newPage();
            	
                //Page page = browser.newPage();
                page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
                System.out.println("Title: " + page.title());
                PlaywrightAssertions.assertThat(page).hasTitle(Pattern.compile("OrangeHRM"));
                System.out.println("Page title assertion passed!");
            }
            finally
            {
                browser.close();
            }
        }
        catch (Exception e) 
        {
            e.printStackTrace();
        }
    }
}
