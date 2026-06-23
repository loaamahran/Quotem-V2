package Utils.media;

import Utils.TimeUtils;
import Utils.logs.LogsManager;
import Utils.report.AllureAttachmentManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;

public class ScreenShotUtils {
public static final String SCREENSHOT_PATH="test-output/screenshots/";

//TODO:Full Page Screenshot
public static void takePageScreenshot(WebDriver driver, String screenShotName) throws IOException {
   try{ File source=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
    File dest=new File(SCREENSHOT_PATH+screenShotName+ TimeUtils.getTimestamp() +".png");
FileUtils.copyFile(source,dest);
LogsManager.info("Screenshot has taken successfully:",screenShotName);
       AllureAttachmentManager.attachScreenshot(screenShotName,dest.getAbsolutePath());
   }
catch (Exception e){
    LogsManager.error("Failed to get screenshot: ", e.getMessage());
}   }
//TODO:Element Screenshot
public void takeElementScreenshot(WebDriver driver,String screenShotName, By elementSelector){

try {
    File source = driver.findElement(elementSelector).getScreenshotAs(OutputType.FILE);
    String ariaName=driver.findElement(elementSelector).getAccessibleName();
    File dest = new File(SCREENSHOT_PATH + ariaName + TimeUtils.getTimestamp() + ".png");
    FileUtils.copyFile(source, dest);
    LogsManager.info("Element screenshot has taken successfully:", screenShotName);
    AllureAttachmentManager.attachScreenshot(screenShotName,dest.getAbsolutePath());
}
catch (Exception e){
    LogsManager.error("Failed to get element screenshot: ", e.getMessage());
}
}}
