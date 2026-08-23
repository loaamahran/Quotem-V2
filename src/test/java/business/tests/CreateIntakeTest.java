package business.tests;

import Utils.TimeUtils;
import Utils.dataReader.JsonReader;
import io.qameta.allure.Step;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;
import pages.business.IntakeListPage;
import pages.business.IntakePage;
import pages.business.LoginPage;
import pages.business.NavbarPage;

public class CreateIntakeTest extends BaseTest{
String title;
String specifications;
String suggestions;
String attachment;
String email;
String password;
String project;
@BeforeSuite
public void loadData(){
    JsonReader loginData=new JsonReader("Login");
     email=loginData.getJsonData("email");
     password=loginData.getJsonData("password");
    testData=new JsonReader("Intake");
    title=testData.getJsonData("title")+ TimeUtils.getTimestamp();
    specifications=testData.getJsonData("specifications");
    project=testData.getJsonData("project");
    suggestions=testData.getJsonData("suggestions");
    attachment=testData.getJsonData("attachment");
}
@BeforeMethod
public void configure(){
 new LoginPage(driver).loginWithEmail(email,password);
 new NavbarPage(driver).navigateToIntake();
}
@Test(groups = {"regression"},priority = 2)
@Step("Create Valid intake")
public void validIntake()
{new IntakePage(driver).createIntake(title,project,specifications,suggestions,attachment);
}
@Test(groups = {"regression"},priority = 3)

    public void navigate(){
   new IntakeListPage(driver).navigateToIntakeDetailsPage();
}
}
