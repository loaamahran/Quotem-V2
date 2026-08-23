package business.tests;

import Utils.dataReader.JsonReader;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;
import pages.business.IntakeListPage;
import pages.business.LoginPage;
import pages.business.NavbarPage;

public class IntakeClarificationTest extends BaseTest{
    String email;
    String password;
    String comment;

    @BeforeSuite
    public void loadData() {
        JsonReader loginData = new JsonReader("Login");
        email = loginData.getJsonData("email");
        password = loginData.getJsonData("password");
        testData=new JsonReader("Intake");
        comment=testData.getJsonData("comment");
    }
@BeforeMethod
public void configure() {
    new LoginPage(driver).loginWithEmail(email, password);
    new NavbarPage(driver).navigateToIntake();
}
@Test(groups = {"regression"},priority = 3)
public void navigateToIntakeDetailsTest()
{new IntakeListPage(driver).navigateToIntakeDetailsPage().addIntakeComment(comment);
}
}