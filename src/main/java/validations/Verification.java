package validations;

import Utils.WaitUtils;
import Utils.actions.ElementsUtils;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class Verification extends BaseAssertion{
/*
Hard assertions
 */

    public Verification() {
        super();
    }
    public Verification(WebDriver driver) {
        super(driver);
    }


    @Override
    public void assertTrue(boolean condition, String message) {
        Assert.assertTrue(condition,message);
    }

    @Override
    protected void assertFalse(boolean condition, String message) {
Assert.assertFalse(condition,message);
    }

    @Override
    public void assertEqual(String actual, String expected, String message) {

        Assert.assertEquals(actual,expected,message);
    }
}
