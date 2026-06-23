package Drivers;

import Utils.dataReader.PropertyReader;
import org.apache.logging.log4j.core.config.Property;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ChromeFactory extends AbstractDriver{
    public ChromeOptions options(){
     ChromeOptions options=new ChromeOptions();
     options.addArguments("--disable-notifications");
     options.addArguments("--disable-popup-blocking");
     options.addArguments("--start-maximized");
     options.getBrowserName();
        String executionType = PropertyReader.getProperty("executionType");
        if (executionType != null &&
                (executionType.equalsIgnoreCase("LocalHeadless") ||
                        executionType.equalsIgnoreCase("Remote"))) {
            options.addArguments("--headless");
        }

        return options;
    }

    @Override
    public WebDriver createDriver() {
    return new ChromeDriver(options());
    }
}
