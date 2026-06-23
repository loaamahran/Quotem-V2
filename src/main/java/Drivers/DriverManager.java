package Drivers;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ThreadGuard;

public class DriverManager {

    // One isolated WebDriver per thread
    private static final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    private DriverManager() {}

    public static void initDriver(String browserName) {
        if (driverThreadLocal.get() != null) {
            quitDriver(); // clean up stale driver on this thread before creating new one
        }
        WebDriver driver = DriverFactory.getDriver(browserName).createDriver();
        driverThreadLocal.set(ThreadGuard.protect(driver)); // ThreadLocal = isolation, ThreadGuard = safety net
    }

    public static WebDriver getDriver() {
        WebDriver driver = driverThreadLocal.get();
        if (driver == null) {
            throw new IllegalStateException(
                    "Driver not initialized on this thread. Call initDriver() first."
            );
        }
        return driver;
    }

    public static void quitDriver() {
        WebDriver driver = driverThreadLocal.get();
        if (driver != null) {
            driver.quit();
            driverThreadLocal.remove(); // critical — prevents memory leaks in thread pools
        }
    }
}