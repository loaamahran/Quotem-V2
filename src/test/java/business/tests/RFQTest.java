package business.tests;


import Drivers.UITest;
import Utils.TimeUtils;
import Utils.dataReader.JsonReader;
import business.tests.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Step;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;
import pages.business.LoginPage;
import pages.business.RFQPage;
import pages.business.RequisitionsPage;

import static Utils.dataReader.JsonReader.getJsonData;
@UITest
@Epic("RFQ")
public class RFQTest extends BaseTest {
    String projectName;
    String departmentName;
    String justification;
    String title;
    String referenceNumber;
    String paymentMethod;
    String email;
    String password;
    String catalogItemName1;
    String quantity;
    String catalogItemDescription1;
    String catalogItemName2;
    String quantity2;
    String catalogItemDescription2;
    String categoryName;
    String draftTitle;
    String emptyTitle;
    String procurementActivity;
    @BeforeSuite
    public void loadTestData() {
        JsonReader loginData = new JsonReader("Login");
        email    = loginData.getJsonData("email");
        password = loginData.getJsonData("password");


        testData = new JsonReader("RFQ");


         projectName=getJsonData("projectName");
         departmentName=getJsonData("departmentName");
         paymentMethod=getJsonData("paymentMethod");
         justification=getJsonData("justification");
         title=getJsonData("title")+ TimeUtils.getTimestamp();
         referenceNumber=getJsonData("referenceNumber")+TimeUtils.getSimpleTimestamp();
         catalogItemName1=getJsonData("catalogItemName1");
         quantity=getJsonData("quantity");
         catalogItemDescription1=getJsonData("catalogItemDescription1");
        catalogItemName2=getJsonData("catalogItemName2");
        quantity2=getJsonData("quantity2");
        catalogItemDescription2=getJsonData("catalogItemDescription2");
        categoryName=getJsonData("categoryName");
        draftTitle=getJsonData("draftTitle")+TimeUtils.getTimestamp();
    emptyTitle=getJsonData("emptyTitle");
    procurementActivity=getJsonData("procurementActivity");}
    @BeforeMethod
    public void login() {
 //Driver exists here — created by BaseTest @BeforeMethod first
        new LoginPage(driver)
                .loginWithEmail(email, password);
    new RequisitionsPage(driver).NavigateToRFQPage();
    }


@Test(groups = {"regression"},priority = 5)
@Step("Create RFQ using public bid option")
@Description("Generating RFQ using public bid,clarification meeting,department,reference number,etc..")
public void validPublicBidRFQ(){

 new RFQPage(driver).mainInfo(title,referenceNumber,justification,projectName,procurementActivity,departmentName,paymentMethod)
         .itemSelection(catalogItemName1,quantity,catalogItemDescription1).supplyChannel(categoryName).submitAction().detailsValidationWithTitle(title);
}
@Test(groups = {"regression"},priority = 6)
@Step("Create Draft RFQ")
@Description("Create Draft RFQ with title only")
public void validSaveAsDraft(){
new RFQPage(driver).createDraftWithTitle(draftTitle);
}

@Test
@Step("Create invalid Draft")
@Description("Create invalid draft without any data")
public void invalidSaveAsDraft(){
new RFQPage(driver).createDraftWithTitle(" ");
new RFQPage(driver).emptyDraftValidation(emptyTitle);
    }
}

