package validations;

import Utils.WaitUtils;
import Utils.actions.ElementsUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import static Utils.WaitUtils.fluentWait;

public abstract class BaseAssertion {
/*This class is the base for all assertion classes, it will contain common methods and utilities for assertions, such as:
- A method to compare expected and actual values, and throw an assertion error if they do not
* */
protected  WebDriver driver;
protected WaitUtils waitUtils;
protected ElementsUtils elementsUtils;

    protected BaseAssertion() {

    }

    protected BaseAssertion(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
        this.elementsUtils = new ElementsUtils(driver);
    }
   //TODO:Assert True Function
   protected abstract void assertTrue(boolean condition,String message);
  //TODO:Assert False Function
  protected abstract void assertFalse(boolean condition,String message);
  //TODO:Assert Equals Function
  protected abstract void assertEqual(String actual,String expected,String message);
protected void equals(String actual,String expected,String message){
    assertEqual(actual,expected,message);
}
protected void isVisible(By locator)
{
    boolean flag = fluentWait().until(d ->
    {
        try {
            d.findElement(locator).isDisplayed();
            return true;
        } catch (Exception e) {
            return false;
        }
    });
    assertTrue(flag, "Element is not visible: " + locator);
}}