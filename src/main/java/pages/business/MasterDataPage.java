package pages.business;

import Drivers.GUIDriver;
import Utils.logs.LogsManager;
import org.openqa.selenium.By;

public class MasterDataPage {
    private GUIDriver driver;

    public MasterDataPage(GUIDriver driver) {
        this.driver = driver;
    }
 private final By plantTabLocator=By.xpath("//button[contains(text(),'Plants')]");
 private final By createPlantButton=By.xpath("//button[contains(text(),'Create')]");
 private final By plantCodeLocator=By.id("plant-code");
 private final By plantDescriptionLocator=By.id("plant-description");
 private final By flagDropDownLocator=By.id("plant-flag");
 private final By createButtonLocator=By.xpath("//button[contains(text(),'Cancel')]/following-sibling::button[contains(text(),'Create')]");
 private final By flagOptionsLocator(String text){
 return By.xpath("//li[contains(text(),'"+text+"')]");
 }
 protected MasterDataPage navigateToPlantsTab() {
 driver.element().click(plantTabLocator);
     LogsManager.info("Move to plant tab");
  driver.element().click(createPlantButton);
  LogsManager.info("Click on create plant button");
 return this;}
 public MasterDataPage createFullPlant(String code,String description,String flag)
 {navigateToPlantsTab();
   driver.element().typing(code,plantCodeLocator);
   LogsManager.info("Plant code is added"+code);
   driver.element().typing(description,plantDescriptionLocator);
     LogsManager.info("Plant description is added"+description);
driver.element().click(flagDropDownLocator);
driver.element().click(flagOptionsLocator(flag));
driver.element().click(createButtonLocator);

return this;
 }
 public MasterDataPage createPlantWithCode(String code)
 {navigateToPlantsTab();
     driver.element().typing(code,plantCodeLocator);
     driver.element().click(createButtonLocator);
     LogsManager.info("Plant code is added"+code);
 return this;}
public MasterDataPage validateCreatedPlant(){
  //driver.verify().assertTrue(driver.element().getText(plantCodeLocator));
return this;}
}
