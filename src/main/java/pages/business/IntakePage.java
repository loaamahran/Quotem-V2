package pages.business;

import Drivers.GUIDriver;
import Utils.logs.LogsManager;
import org.openqa.selenium.By;

public class IntakePage {
    GUIDriver driver;
    public IntakePage(GUIDriver driver) {
    this.driver=driver;}
private final By createLocator=By.xpath("//button[contains(text(),'Create')]") ;
private final By titleLocator= By.name("title");
private final By specificationLocator=By.name("specifications");
private final By suggestionLocator=By.name("suggestions");
private final By deliveryDateLocator=By.cssSelector("button[aria-label='Choose date']");
private final By dateValueLocator=By.xpath("//button[text()='30']");
private final By projectLocator=By.id("react-select-2-input");
private final By attachmentLocator=By.cssSelector("input[type='file']");
private final By submitButtonLocator=By.xpath("//button[contains(text(),'Create')]");
private final By cancelButtonLocator=By.xpath("//button[contains(text(),'Cancel')]");

private final By projectLocatorOption(String project){
return By.xpath("//div[contains(text(),'"+project+"')]");
}

public IntakeDetailsPage createIntake(String title,String project,String specifications,String suggesstion,String attachment){
driver.element().click(createLocator);
    driver.element().typing(title,titleLocator);
LogsManager.info("Intake Title Added "+title);
driver.element().click(projectLocator);
    LogsManager.info("Intake Project Dropdown Clicked ");
driver.element().click(projectLocatorOption(project));
LogsManager.info("Project Option Selected"+project);
driver.element().click(deliveryDateLocator);
driver.element().click(dateValueLocator);
driver.element().typing(specifications,specificationLocator);
LogsManager.info("Intake Specifications added"+specifications);
driver.element().typing(suggesstion,suggestionLocator);
    LogsManager.info("Intake suggesstion  added"+suggesstion);

driver.element().uploadFile(attachment,attachmentLocator);
    LogsManager.info("Intake file attachment uploaded"+attachment);

driver.element().click(submitButtonLocator);
LogsManager.info("Intake created successfully");
    return new IntakeDetailsPage(driver);
}
}
