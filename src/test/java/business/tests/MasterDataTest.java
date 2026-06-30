package business.tests;

import Utils.dataReader.JsonReader;
import io.qameta.allure.Step;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;
import pages.business.LoginPage;
import pages.business.MasterDataPage;
import pages.business.NavbarPage;

import static Utils.dataReader.JsonReader.getJsonData;

public class MasterDataTest extends BaseTest {
    String plantCode1;
    String plantCode2;

    String plantDescription1;
    String plantFlag1;
    String email;
    String password;

    @BeforeSuite
    public void loadTestData() {
        JsonReader loginData = new JsonReader("Login");
        email = loginData.getJsonData("email");
        password = loginData.getJsonData("password");
        testData = new JsonReader("MasterData");
   plantFlag1=testData.getJsonData("plantFlag1");
    plantCode1=testData.getJsonData("plantCode1");
    plantDescription1=getJsonData("plantDescription1");
        plantCode2=testData.getJsonData("plantCode2");}
 @BeforeMethod
 public void configure(){
new LoginPage(driver).loginWithEmail(email,password);
new NavbarPage(driver).navigateToMasterDataPage();
}
@Test
@Step("Create Plant with full details")
public void validFullPlant()
{new MasterDataPage(driver).createFullPlant(plantCode1,plantDescription1,plantFlag1);

}
@Test
@Step("Create Plant with code")
public void validPlantWithCode(){
new MasterDataPage(driver).createPlantWithCode(plantCode2);}}
