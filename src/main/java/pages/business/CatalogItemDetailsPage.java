package pages.business;

import Drivers.GUIDriver;

public class CatalogItemDetailsPage {
    GUIDriver driver;
    public CatalogItemDetailsPage(GUIDriver driver) {
    this.driver=driver;}
  public CatalogItemDetailsPage itemDetailsValidation(String expected){
  String actual=driver.browser().getCurrentURL();
  driver.verify().assertTrue(actual.contains(expected),"Current URL:"+actual);

  return this;}
}
