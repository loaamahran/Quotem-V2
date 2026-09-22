package business.tests;

import Utils.TimeUtils;
import Utils.dataReader.JsonReader;
import io.qameta.allure.Epic;
import io.qameta.allure.Step;
import org.testng.annotations.*;
import pages.business.CatalogItemDetailsPage;
import pages.business.CreateCatalogItemPage;
import pages.business.LoginPage;
import pages.business.NavbarPage;

public class CreateItemTest extends BaseTest {
    String email;
    String password;
    String itemCode;
    String itemName;
    String categoryCode;
    String productHierarchyDescription;
    String UOM;
    String plant;
    String stock;
    String leadTime;
    String price;
    String nameAR;
    String expectedURLDetails;

    @BeforeSuite
    public void loadData() {
        JsonReader loginData = new JsonReader("Login");
        email = loginData.getJsonData("email");
        password = loginData.getJsonData("password");
        testData = new JsonReader("Catalog");
        itemCode = testData.getJsonData("itemCode") + TimeUtils.getTimestamp();
        itemName = testData.getJsonData("itemName") + TimeUtils.getTimestamp();
        categoryCode = testData.getJsonData("categoryCode");
        productHierarchyDescription = testData.getJsonData("productHierarchyDescription");
        UOM = testData.getJsonData("UOM");
        plant = testData.getJsonData("plant");
        price=testData.getJsonData("price");
        leadTime=testData.getJsonData("leadTime");
        stock=testData.getJsonData("stock");
    nameAR=testData.getJsonData("namAR")+TimeUtils.getTimestamp();
    expectedURLDetails=testData.getJsonData("detailsExpectedURL");}

    @BeforeMethod
    public void configure() {
        new LoginPage(driver).loginWithEmail(email, password);
        new NavbarPage(driver).catalogDropdown();
        new NavbarPage(driver).navigateToCatalogList().navigateToCreate();
    }
@Test
@Step("Create Catalog Item with name,code,category code,product hierarchy description,plant and UOM")
public void createCatalogItemTC()
{new CreateCatalogItemPage(driver).createItemWithRequiredFields(itemCode,itemName,categoryCode,productHierarchyDescription,plant,UOM);
   // new CatalogItemDetailsPage(driver).itemDetailsValidation(expectedURLDetails);
}

@Test
@Step("Create Catalog Item with all fields")

public void createCatalogItemWithAllFieldsTC(){
new CreateCatalogItemPage(driver).createItemWithAllFields(itemCode,itemName,nameAR,categoryCode,productHierarchyDescription,plant,UOM,stock,leadTime,price);
    //new CatalogItemDetailsPage(driver).itemDetailsValidation(expectedURLDetails);
}
@Test
    public void createInactiveItemTC(){
    new CreateCatalogItemPage(driver).deactivateItem();
    createCatalogItemTC();
}
}