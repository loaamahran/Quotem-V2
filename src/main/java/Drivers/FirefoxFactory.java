package Drivers;

import Utils.dataReader.PropertyReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class FirefoxFactory extends AbstractDriver{
    private FirefoxOptions options() {
        FirefoxOptions options = new FirefoxOptions();
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--maximize-window");
        options.getBrowserName();
        if(PropertyReader.getProperty("ExecutionType").equalsIgnoreCase("LocalHeadless")|
                PropertyReader.getProperty("ExecutionType").equalsIgnoreCase("Remote")){
            options.addArguments("--headless");
        }
        return options;
    }


  public WebDriver createDriver(){
        return new FirefoxDriver(options());
    }
}

