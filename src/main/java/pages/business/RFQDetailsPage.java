package pages.business;

import Drivers.GUIDriver;
import org.openqa.selenium.By;

public class RFQDetailsPage {
    private final GUIDriver driver;

    public RFQDetailsPage(GUIDriver driver) {
        this.driver=driver;
    }
    private By pageTitleLocator(String title){
     return By.xpath("//span[contains(text(),'"+title+"')]");
    }
    public RFQDetailsPage detailsValidationWithTitle(String title) {
        String actual = driver.element().getText(pageTitleLocator(title));
        String expected = title;
        return this;
    }
}

