package Drivers;

import Utils.dataReader.PropertyReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class EdgeFactory extends AbstractDriver{

  private EdgeOptions options(){
  EdgeOptions options =new EdgeOptions();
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
  @Override
    public WebDriver createDriver(){
      return new EdgeDriver(options());
  }
}
