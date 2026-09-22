package Utils.actions;
import Utils.logs.LogsManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static Utils.WaitUtils.fluentWait;

public class ElementsUtils {
    private static WebDriver driver;

    public ElementsUtils(WebDriver driver) {
        ElementsUtils.driver = driver;

    }

    //TODO:Clicking Function
    public static void click(By locator) {
        //Won't get out from wait until making the action
        fluentWait().until(d ->
                {
                    try {
                        WebElement element = d.findElement(locator);
                        scrollToElement(locator);
                        element.click();
                        LogsManager.info("Clicked on element: ", locator.toString());
                        return true;

                    } catch (Exception e) {
                        LogsManager.info("Element not clickable yet: ", locator.toString(), " - retrying...");
                        return false;
                    }
                }

        );
    }


    //TODO:Send Data Function
    public static void typing(String text, By locator) {
        fluentWait().until(d ->
                {
                    try {
                        WebElement element = d.findElement(locator);
                        scrollToElement(locator);
                        element.sendKeys(text);
                        LogsManager.info("Typed text: ", text, " into element: ", locator.toString());
                        return true;

                    } catch (Exception e) {
                        LogsManager.info("Element not interactable yet: ", locator.toString(), " - retrying...");
                        return false;
                    }

                }


        );
    }

    //TODO: Get Text Function
    public static String getText(By locator) {
        return fluentWait().until(d ->
                {
                    try {
                        WebElement element = d.findElement(locator);
                        scrollToElement(locator);
                        String text = element.getText();
                        LogsManager.info("Got text: ", text, " from element: ", locator.toString());
                        return text;

                    } catch (Exception e) {
                        LogsManager.info("Unable to get text from element: ", locator.toString(), " - retrying...");
                        return null;
                    }
                }

        );
    }


    //TODO:Upload File Function
    public static void uploadFile(String filePath, By locator) {
        fluentWait().until(d ->
                {
                    try {
                        WebElement element = d.findElement(locator);
                        scrollToElement(locator);
                        String filePathAbsolute = System.getProperty("user.dir") + File.separator + filePath;
                        element.sendKeys(filePathAbsolute);
                        LogsManager.info("File uploaded: ", filePath, " using element: ", locator.toString());
                        return true;
                    } catch (Exception e) {
                        LogsManager.info("Unable to upload file: ", filePath, " using element: ", locator.toString(), " - retrying...");
                        return false;
                    }

                }
        );
    }


    //TODO:Locator to Element
    public WebElement findElement(By locator) {
        return driver.findElement(locator);
    }

    //TODO:Scroll To Element Function
    public static void scrollToElement(By locator) {
        fluentWait().until(d ->
                {
                    try {
                        WebElement element = d.findElement(locator);
                        ((org.openqa.selenium.JavascriptExecutor) d).executeScript("arguments[0].scrollIntoView({behaviour:'auto',block:'center',inline:'center'});", element);
                        return true;
                    } catch (Exception e) {
                        LogsManager.info("Element not interactable yet: ", locator.toString(), " - retrying...");
                        return false;
                    }
                }


        );
    }
    public static void waitForElementInvisibility(By locator) {
        fluentWait().until(d -> {
            try {
                return d.findElements(locator).isEmpty()
                        || !d.findElement(locator).isDisplayed();
            } catch (Exception e) {
                return true; // stale/gone counts as invisible
            }
        });
    }
  //TODO:Get Dropdowns Options
  public List<String> getDropdownOptions(By optionLocator) {
      List<WebElement> options = driver.findElements(optionLocator);
      List<String> values = new ArrayList<>();

      for (WebElement option : options) {
          values.add(option.getText().trim());
      }
      return values;}
    public void selectFromDropdown(By trigger, By optionLocator, String value) {
        driver.findElement(trigger).click(); // open dropdown

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(optionLocator));

        List<WebElement> options = driver.findElements(optionLocator);
        options.stream()
                .filter(o -> o.getText().trim().equalsIgnoreCase(value))
                .findFirst()
                .ifPresent(WebElement::click);
    }
    //TODO:Generate Random Number
    public static int generateRandomNumber(int upperbound)
    {return new Random().nextInt(upperbound);
    }

}