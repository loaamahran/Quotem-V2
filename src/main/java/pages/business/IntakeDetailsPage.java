package pages.business;

import Drivers.GUIDriver;
import Utils.logs.LogsManager;
import groovy.util.logging.Log;
import org.openqa.selenium.By;

public class IntakeDetailsPage {

GUIDriver driver;
    public IntakeDetailsPage(GUIDriver driver) {
    this.driver=driver;}


private final By intakeClarificationLocator= By.name("comment");
private final By sendCommentButtonLocator=By.cssSelector("button[aria-label='Add Clarification']");
public IntakeDetailsPage addIntakeComment(String comment)
{driver.element().typing(comment,intakeClarificationLocator);
    LogsManager.info("Intake Comment is added"+comment);
    driver.element().click(sendCommentButtonLocator);
    LogsManager.info("Intake Comment is sent successfully");
    return this;
}}

