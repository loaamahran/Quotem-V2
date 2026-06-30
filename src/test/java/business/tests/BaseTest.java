package business.tests;

import Drivers.GUIDriver;
import Drivers.UITest;
import Drivers.WebDriverProvider;
import Utils.dataReader.JsonReader;
import Utils.dataReader.PropertyReader;
import Utils.logs.LogsManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import pages.business.NavbarPage;
@UITest
public class BaseTest implements WebDriverProvider {


    protected GUIDriver driver;
     JsonReader testData;

    protected NavbarPage navbarPage;  //  available to all tests

    @BeforeSuite
    public void globalSetup() {
        LogsManager.info("Properties loaded successfully");
    }

    @BeforeMethod
    public void setup() {
        driver    = new GUIDriver();
       // testData  = new JsonReader("Login");
        navbarPage = new NavbarPage(driver);
        navbarPage.getBaseURL()  ;    // opens app
        LogsManager.info("Test setup complete");
    }

    @Override
    public WebDriver getWebDriver() {
        return driver.get();
    }
   //@AfterMethod
   /*public void tearDown() throws InterruptedException {
        driver.quitDriver();
        LogsManager.info("Driver closed");
  }*/
}
