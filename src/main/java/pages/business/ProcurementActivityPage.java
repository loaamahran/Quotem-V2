package pages.business;

import Drivers.GUIDriver;
import Utils.logs.LogsManager;
import io.qameta.allure.Step;
import org.openqa.selenium.AcceptedW3CCapabilityKeys;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProcurementActivityPage {
    private GUIDriver driver;
    public ProcurementActivityPage(GUIDriver driver) {
        this.driver = driver;
    }
private final By newActivityButton=By.xpath("//button[contains(text(),'New Activity')]");
private final By activityNameInputLocator=By.id("activity-name");
private final By plannedCostInputLocator=By.id("planned-cost");
private final By createActivityButton=By.xpath("//button[contains(text(),'Create Activity')]");
private final By cancelActivityButton=By.xpath("//button[contains(text(),'Cancel')]");
@Step("Create New Procurement Activity")
public ProcurementActivityPage createNewActivity(String name,String cost){
driver.element().click(newActivityButton);
    LogsManager.info("New Activity Button is clicked");
    driver.element().typing(name,activityNameInputLocator);

    LogsManager.info("Activity Name is added"+name);
    driver.element().typing(cost,plannedCostInputLocator);

    LogsManager.info("Activity Cost is added"+cost);
    driver.element().click(createActivityButton);
    LogsManager.info("New Procurement Activity Created Successfully with name:"+name+" and cost:"+cost);

    return this;
}
public ProcurementActivityPage validation(String text){
    String actual=driver.element().getText(activityNameInputLocator);
driver.verify().assertEqual(actual,text,"Created Activity name is "+actual);
return this;
}
}
