package browser;

import com.microsoft.playwright.*;
import web.utils.config.ConfigLoader;

public class BrowserManager {
    private static Playwright playwright;
    private static Browser browser;
    private static BrowserContext context;
    private static Page page;

    public static BrowserContext getBrowserContext(){
        return context;
    }

    public static Page getPage(){
        return page;
    }
    private BrowserManager() {}
    public static void initBrowser() {
        if(playwright == null) {
            String browserName = ConfigLoader.getKey("browser");
            Boolean headless = ConfigLoader.getBoolean("headless");
            String baseURL  = ConfigLoader.getKey("baseUrl");
            playwright = Playwright.create();
            browser = launchBrowser(browserName, headless);
            context = browser.newContext();
            page = context.newPage();
            page.navigate(baseURL);
        }

    }

    public static Browser launchBrowser(String browserName, boolean headless) {
        BrowserType.LaunchOptions options = new BrowserType.LaunchOptions().setHeadless(headless);

        return switch (browserName.toLowerCase()) {
            case "chrome" -> playwright.chromium().launch(options);
            case "firefox" -> playwright.firefox().launch(options);
            case "webkit" -> playwright.webkit().launch(options);
            default -> playwright.chromium().launch(options);
        };

    }

    public static void closeBrowser(){
        if(playwright != null){
            playwright.close();
            playwright = null;
        }
    }
}
