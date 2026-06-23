package validations;

import Utils.WaitUtils;
import Utils.actions.ElementsUtils;
import Utils.logs.LogsManager;
import org.openqa.selenium.WebDriver;
import org.testng.asserts.SoftAssert;

public class Validation extends BaseAssertion {

    /*
Soft assertions
*/
    private static boolean used=false;
    protected SoftAssert softAssert=new SoftAssert();
    public Validation() {
        super();
    }
    public Validation(WebDriver driver) {
        super(driver);
    }
    @Override
    protected void assertTrue(boolean condition, String message) {
        used=true;
    softAssert.assertTrue(condition,message);
    }

    @Override
    protected void assertFalse(boolean condition, String message) {
        used=true;
softAssert.assertFalse(condition,message);

    }

    @Override
    protected void assertEqual(String actual, String expected, String message) {
softAssert.assertEquals(actual,expected,message);
    }
public static void assertAll(SoftAssert softAssert) {
try {
    if (!used)return;
softAssert.assertAll();
}
catch (AssertionError e){
    LogsManager.error("Soft assertion failed: ", e.getMessage());
    throw e;
}
finally {
    // Reset the SoftAssert instance for the next test
    softAssert=new SoftAssert();
}
}
}
