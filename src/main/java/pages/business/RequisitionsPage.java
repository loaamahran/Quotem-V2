package pages.business;

import Drivers.GUIDriver;
import org.openqa.selenium.By;

public class RequisitionsPage {
    private GUIDriver driver;
    public RequisitionsPage(GUIDriver driver) {
    this.driver = driver;}
    private final By createDropDownLocator= By.xpath("//button[contains(text(),'Create')]");
    private final By RFQOptionLocator=By.xpath("//span[contains(text(),'Quotations')]");
    private final By filterDropdownLocator=By.xpath("//button[contains(text(),'Filters')]");

public RFQPage NavigateToRFQPage(){
new NavbarPage(driver).navigateToRequisitions();
driver.element().click(createDropDownLocator);
driver.element().click(RFQOptionLocator);
return new RFQPage(driver);
}
}

