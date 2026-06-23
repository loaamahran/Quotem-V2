package Utils.actions;

import Utils.WaitUtils;
import Utils.logs.LogsManager;
import org.openqa.selenium.WebDriver;

import static Utils.WaitUtils.fluentWait;

public class BrowserUtils {
static WebDriver driver;
WaitUtils waitUtils;
    public BrowserUtils(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }
//TODO Navigate to URL
    public static void NavigateToURL(String url){
        driver.get(url);
        LogsManager.info("Navigated to URL: " + url);
    }
    //TODO:Get Current URL Function
    public static String getCurrentURL() {
        fluentWait().until(d ->
                {
                    try {
                        String url = d.getCurrentUrl();
                        LogsManager.info("Current URL: ", url);
                        return url;
                    } catch (Exception e) {
                        LogsManager.info("Unable to get current URL - retrying...");
                        return null;
                    }
                }

        );
        return driver.getCurrentUrl();
    }
//TODO:Refresh  Page Function
    public void refreshPage() {
        driver.navigate().refresh();
        LogsManager.info("Page refreshed");
    }
//TODO Maximize Window Function
    public void maximizeWindow() {
        driver.manage().window().maximize();
        LogsManager.info("Window maximized");
    }
    // TODO:Close the current window
    public void closeCurrentWindow() {
        driver.close();
    }

    public String waitForURLToChange(String currentURL) {
        return waitUtils.fluentWait().until(d -> {
            String newURL = d.getCurrentUrl();
            if (!newURL.equals(currentURL)) {  // ✅ wait until URL actually changes
                LogsManager.info("URL changed to: " + newURL);
                return newURL;
            }
            return null; // keep retrying
        });
    }
}
