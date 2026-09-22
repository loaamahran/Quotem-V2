package business.tests;

import Utils.TimeUtils;
import Utils.dataReader.JsonReader;
import Utils.dataReader.PropertyReader;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;
import pages.business.LoginPage;
import pages.business.NavbarPage;
import pages.business.ProcurementActivityPage;
import pages.business.RequisitionsPage;

public class ProcurementActivityTest extends BaseTest {
    String activityName;
    String activityCost;
    String email;
    String password;

    @BeforeSuite
    public void loadTestData() {
        JsonReader loginData = new JsonReader("Login");
        email = loginData.getJsonData("email");
        password = loginData.getJsonData("password");
        testData = new JsonReader("ProcurementActivity");
        activityName = JsonReader.getJsonData("activityName")+ TimeUtils.getSimpleTimestamp();
        activityCost = JsonReader.getJsonData("activityCost");

    }
@BeforeMethod
public void login() {
    //Driver exists here — created by BaseTest @BeforeMethod first
    new LoginPage(driver)
            .loginWithEmail(email, password);
    new NavbarPage(driver).navigateToProcurementActivity();
}
@Test(groups = {"regression"},priority = 7)
public void createNewValidActivity(){
//  new ProcurementActivityPage(driver).createNewActivity(activityName,activityCost).validation(activityName);
}

}