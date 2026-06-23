package Drivers;

import Utils.actions.BrowserUtils;
import Utils.actions.ElementsUtils;
import Utils.dataReader.PropertyReader;
import Utils.logs.LogsManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ThreadGuard;
import validations.Validation;
import validations.Verification;

/*This approach called wrapping driver
No need for any static method
*
* */
public class GUIDriver {
    private final String browser = PropertyReader.getProperty("browserType");
    private ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    public GUIDriver() {
        LogsManager.info("Initializing GUIDriver with browser: " + browser);
        Browser browserType = Browser.valueOf(browser.toUpperCase());
        LogsManager.info("Starting driver for browser: " + browserType);
        AbstractDriver abstractDriver = browserType.getDriverFactory(); //local
        WebDriver driver = ThreadGuard.protect(abstractDriver.createDriver());
        driverThreadLocal.set(driver);
    }

    public BrowserUtils browser() {
        return new BrowserUtils(get());
    }

    public ElementsUtils element() {
        return new ElementsUtils(get());
    }

    public Validation validate() {
        return new Validation(get());
    }

    public Verification verify() {
        return new Verification(get());
    }

    public WebDriver get() {
        return driverThreadLocal.get();
    }

    public void quitDriver() {
        if (driverThreadLocal.get() != null) {
            driverThreadLocal.get().quit();
            driverThreadLocal.remove();
            LogsManager.info("Driver quit successfully");
        }
    }
}