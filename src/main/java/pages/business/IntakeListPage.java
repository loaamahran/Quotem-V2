package pages.business;

import Drivers.GUIDriver;
import org.openqa.selenium.By;

public class IntakeListPage {

    GUIDriver driver;
    public IntakeListPage(GUIDriver driver) {
        this.driver=driver;}

private final By intakeDetailsLocator= By.xpath("//td[@data-index='8']//span[@aria-label='View Details']/button");
public IntakeDetailsPage navigateToIntakeDetailsPage(){
    new NavbarPage(driver).navigateToIntake();
    driver.element().click(intakeDetailsLocator);
return new IntakeDetailsPage(driver);}}


