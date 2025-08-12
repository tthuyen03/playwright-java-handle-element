package basetest;

import browser.BrowserManager;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
    protected BrowserContext context;
    protected Page page;

    @BeforeMethod
    public void setUp(){
        context = BrowserManager.getBrowserContext();
        page = BrowserManager.getPage();
    }

    @AfterMethod
    public void tearDown(){
        if(context != null){
            context.close();
        }
        BrowserManager.closeBrowser();
    }
}
