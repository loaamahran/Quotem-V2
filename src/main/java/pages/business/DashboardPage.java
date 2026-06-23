package pages.business;

import Drivers.GUIDriver;
import Utils.dataReader.PropertyReader;

public class DashboardPage {
    GUIDriver driver;

    public DashboardPage(GUIDriver driver) {
   this.driver=driver; }

    public DashboardPage validLoginValidation() {
        String currentURL = driver.browser().getCurrentURL();
        String expectedURL = PropertyReader.getProperty("dashboardURL");
        driver.verify().assertTrue(currentURL.contains(expectedURL), "Expected URL: " + expectedURL + ", but got: " + currentURL);
        return this;}
}
