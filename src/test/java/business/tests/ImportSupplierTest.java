package business.tests;

import Utils.dataReader.JsonReader;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;
import pages.business.ImportSupplierPage;
import pages.business.LoginPage;
import pages.business.NavbarPage;

import static Utils.dataReader.JsonReader.getJsonData;

public class ImportSupplierTest extends BaseTest{
String importfilePath;
String email;
String password;
    @BeforeSuite
    public void loadTestData() {
        JsonReader loginData = new JsonReader("Login");
        email = loginData.getJsonData("email");
        password = loginData.getJsonData("password");
        testData = new JsonReader("ImportSupplier");
        importfilePath=testData.getJsonData("importFilePath");
    }
    @BeforeMethod
    public void configure(){
        new LoginPage(driver).loginWithEmail(email,password);
        new NavbarPage(driver).navigateToImportSupplierPage();
}
@Test
public void validImportSupplier(){
new ImportSupplierPage(driver).clickImportSupplierButton().importSupplier(importfilePath);
}
}
