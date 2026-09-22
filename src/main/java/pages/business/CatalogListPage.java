package pages.business;

import Drivers.GUIDriver;
import Utils.logs.LogsManager;
import org.openqa.selenium.By;

public class CatalogListPage {
    GUIDriver driver;
    private final By createCatalogItemLocator = By.xpath("//button[contains(text(),'Create')]");

    public CatalogListPage(GUIDriver driver) {
        this.driver = driver;
    }

    //TODO:Open Create Catalog Page
    public CreateCatalogItemPage navigateToCreate() {
        driver.element().click(createCatalogItemLocator);
        LogsManager.info("Navigated to create catalog item page");
        return new CreateCatalogItemPage(driver);
    }
//TODO:Navigate between all and slow moving tab
  private final By categiriesFilter(String text){
   return By.xpath("//button[contains(text(),'"+text+"')]");

  }
public CatalogListPage navigateBetweebTabs(String filter){
driver.element().click(categiriesFilter(filter));
LogsManager.info("Navigated to "+filter+" tab");
        return this;
}}

