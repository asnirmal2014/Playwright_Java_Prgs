package com.pages;

import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext; 
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class PlaywrightManager_8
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
		
		try
		{
			// Create a new Playwright instance
			Playwright playwright = Playwright.create();
	
			// Select the Chromium browser type (you could also use playwright.firefox() or playwright.webkit())
			BrowserType browserType = playwright.chromium();
	
			// Launch the browser instance (by default, this launches in headless mode unless configured otherwise)
			Browser browser = browserType.launch();
	
			// The browser.newContext(): Opens a fresh session without writing browsing data to disk. It is much faster and lighter than launching a whole new browser process.
			// BrowserContext: Holds its own cookies, local/session storage, permissions, cache, and network routing. Pages (tabs) inside the same context share state, while separate contexts stay isolated from each other.
			// BrowserContext browserContext = ...: Stores that session in a typed Java variable so you can open pages (browserContext.newPage()), manage storage/permissions, or close the session (browserContext.close()).
			// Create a new Browser Context (acts like a fresh Incognito/Private window with isolated cookies, cache, and storage)
			BrowserContext browserContext = browser.newContext();
	
			// Create a new Page which represents a single tab or popup within the browser context
			// Create a new page from the browser context and not directly from the browser
			Page page = browserContext.newPage();
	
			// Navigate the page to the specified URL (waits for the 'load' event by default)
			page.navigate("https://www.google.com/");
	
			// Close the browser instance (this automatically closes all associated pages, contexts, and frees up resources)
			browser.close();
			
			// playwright.close(): Shut down the Playwright driver.
			playwright.close();
		}
		catch (Exception e) 
		{
			// TODO: handle exception
		}
		
		
		// To maximize the browser window with full maximize
		// Create a new Playwright instance
		try (Playwright playwright = Playwright.create()) 
		{
			// Select the Chromium browser type (you could also use playwright.firefox() or playwright.webkit())
			// Launch the browser instance (by default, this launches in headless mode unless configured otherwise)
			// Launch Chromium with the "--start-maximized" argument
			/*
			Browser browser = playwright.chromium().launch(
				new BrowserType.LaunchOptions()
					.setHeadless(false)
					.setArgs(Arrays.asList("--start-maximized")));
			*/
			
			Browser browser = playwright.chromium().launch(
					new BrowserType.LaunchOptions()
						.setHeadless(false)
						.setArgs(List.of("--start-maximized")));
			
			/*
				// Standard usage with object arrays
            	String[] fruits = {"Apple", "Banana", "Cherry"};
            	List<String> list = Arrays.asList(fruits);
			*/
			
			// The browser.newContext(): Opens a fresh session without writing browsing data to disk. It is much faster and lighter than launching a whole new browser process.
			// BrowserContext: Holds its own cookies, local/session storage, permissions, cache, and network routing. Pages (tabs) inside the same context share state, while separate contexts stay isolated from each other.
			// BrowserContext browserContext = ...: Stores that session in a typed Java variable so you can open pages (browserContext.newPage()), manage storage/permissions, or close the session (browserContext.close()).
			// Create a new Browser Context (acts like a fresh Incognito/Private window with isolated cookies, cache, and storage)
			// Create a BrowserContext with viewport set to 'null' 
			// This prevents Playwright from forcing a default viewport size (e.g., 1280x720)
			BrowserContext rowserContext = browser.newContext(new Browser.NewContextOptions().setViewportSize(null));
			
			// Create a new Page which represents a single tab or popup within the browser context
			// Create a new page from the browser context and not directly from the browser
			Page page = rowserContext.newPage();
			
			// Navigate the page to the specified URL (waits for the 'load' event by default)
			page.navigate("https://playwright.dev/");
			page.waitForTimeout(3000);
			System.out.println("Title: " + page.title());
			
			// PlaywrightAssertions.assertThat(page).hasTitle(Pattern.compile("Playwright"));
			PlaywrightAssertions.assertThat(page).hasTitle(Pattern.compile("Fast and reliable end-to-end testing for modern web apps | Playwright"));
			
			// Relative path for the file 'PagePrint.png'
			page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("PagePrint.png")));
			
			// Absolute path for the file 'PagePrint.png'
			page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("D:/screenshots/PagePrint.png")));
			
			// Close the browser instance (this automatically closes all associated pages, contexts, and frees up resources)
			browser.close();

			// Shut down the Playwright driver.
			playwright.close();
			
			// The try-with-resources block automatically closes the browser and playwright instances cleanly when it finishes.
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
	}
}
