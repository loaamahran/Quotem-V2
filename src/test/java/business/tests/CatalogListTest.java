package business.tests;

import Utils.dataReader.JsonReader;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;
import pages.business.CatalogListPage;
import pages.business.LoginPage;
import pages.business.NavbarPage;

public class CatalogListTest extends BaseTest{

    String email;
    String password;
    String expectedURL;
    String filter;
    @BeforeSuite
    public void loadData() {
        JsonReader loginData = new JsonReader("Login");
        email = loginData.getJsonData("email");
        password = loginData.getJsonData("password");
    testData=new JsonReader("Catalog");
    expectedURL=testData.getJsonData("expectedURL");
    filter=testData.getJsonData("catalogFilters[2]");}
    @BeforeMethod
    public void configure(){
        new LoginPage(driver).loginWithEmail(email,password);
        new NavbarPage(driver).catalogDropdown();
        new NavbarPage(driver).navigateToCatalogList();
    }

@Test public void navigateToCreateCatalogItem(){

        new CatalogListPage(driver).navigateToCreate().validateCreateItemPageURL(expectedURL);
}
@Test
public void navigateBetweenCatalogTabs()
{new CatalogListPage(driver).navigateBetweebTabs(filter);}}