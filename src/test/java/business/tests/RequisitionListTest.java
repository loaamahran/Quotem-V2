package business.tests;

import Drivers.UITest;
import Utils.dataReader.JsonReader;
import Utils.dataReader.PropertyReader;
import io.qameta.allure.Step;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.business.LoginPage;
import pages.business.RFQPage;
import pages.business.RequisitionsPage;

import static Utils.dataReader.JsonReader.getJsonData;
@UITest

public class RequisitionListTest extends BaseTest{
    String rfqExpectedURL;
    @BeforeMethod
    @Step("Login with valid email and password")

    public void loadTestData() {
        rfqExpectedURL= PropertyReader.getProperty("rfqExpectedURL");
        testData = new JsonReader("Login");
        String email = getJsonData("email");
        String password = getJsonData("password");
        new LoginPage(driver).loginWithEmail(email, password);
    }
@Test
public void navigateToCreateRFQ(){
new RequisitionsPage(driver).NavigateToRFQPage().validation(rfqExpectedURL);
}

}
