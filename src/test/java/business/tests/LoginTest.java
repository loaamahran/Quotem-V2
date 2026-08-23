package business.tests;

import Drivers.UITest;
import Utils.dataReader.JsonReader;
import io.qameta.allure.Step;
import org.openqa.selenium.json.Json;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.business.LoginPage;
import validations.Validation;

import static Utils.dataReader.JsonReader.getJsonData;
@UITest
public class LoginTest extends BaseTest {

    @BeforeClass
    public void loadTestData() {
        testData = new JsonReader("Login");
    }

    @Step("Login with valid email and password")
    @Test(groups = {"regression"},priority = 1)

    public void loginWithValidEmailAndPassword() {
        String email = getJsonData("email");
        String password = getJsonData("password");
        new LoginPage(driver).loginWithEmail(email, password).validLoginValidation();
    }

    @Step("Login with invalid email and password")
    @Test
    public void loginWithInvalidEmailAndPassword() {
        String email = getJsonData("invalidEmail");
        String password = getJsonData("password");
        new LoginPage(driver).loginWithEmail(email, password);
    }
}