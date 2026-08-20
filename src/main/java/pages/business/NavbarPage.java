package pages.business;

import Drivers.GUIDriver;
import Utils.actions.BrowserUtils;
import Utils.actions.ElementsUtils;
import Utils.dataReader.PropertyReader;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class NavbarPage {
    private final GUIDriver driver;
    //Simple Pages Locators
    private final By dashboardLocator = By.cssSelector("a[href='/business/dashboard']");
    private final By intakeLocator = By.cssSelector("a[href='/business/intakes']");
    private final By requisitionsLocator = By.cssSelector("a[href='/business/purchase-requests']");
    private final By procurementActivityLocator = By.cssSelector("a[href='/business/procurement-activities']");
    private final By masterDataLocator = By.cssSelector("a[href='/business/master-data']");
    private final By reportsLocator = By.cssSelector("a[href='/business/reports']");
    private final By settingsLocator = By.cssSelector("a[href='/business/company-setup/company-info']");
    private final By memberLocator = By.cssSelector("a[href='/business//members']");
    private final By approvalCommitteeLocator = By.cssSelector("a[href='/business/suppliers/approval-committee']");

    //Catalog Locators
    private final By catalogParentLocator = By.xpath("//span[text()='Catalog']");
    private final By catalogListLocator = By.cssSelector("a[href='/business/catalog?page=1&perPage=10']");
    private final By catalogHistoryLocator = By.cssSelector("a[href='/business/catalog/history']");

    //Suppliers Locators
    private final By suppliersParentLocator = By.xpath("//span[text()='Suppliers']");
    private final By allSuppliersLocator = By.cssSelector("a[href='/business/suppliers?tab=all']");
    private final By approvedSuppliersLocator = By.cssSelector("a[href='/business/suppliers?tab=approved']");
    private final By pendingSuppliersLocator = By.cssSelector("a[href='/business/suppliers?tab=pendingReview']");
    private final By rejectedSuppliersLocator = By.cssSelector("a[href='/business/suppliers?tab=rejected']");
    private final By blockedSuppliersLocator = By.cssSelector("a[href='/business/suppliers?tab=blocked']");

    public NavbarPage(GUIDriver driver) {
        this.driver = driver;
    }
    @Step("Navigate to Base URL")
    public NavbarPage getBaseURL() {
       driver.browser().NavigateToURL(PropertyReader.getProperty("businessURL"));
        // BrowserUtils.NavigateToURL(PropertyReader.getProperty("businessURL"));
        return this;
    }

    @Step("Navigate to Dashboard Page")
    public DashboardPage navigateToDashboard() {
        ElementsUtils.click(dashboardLocator);
        return new DashboardPage(driver);
    }
  @Step("Navigate to requisitions Page")
    public RequisitionsPage navigateToRequisitions() {
        ElementsUtils.click(requisitionsLocator);
        return new RequisitionsPage(driver);
    }
@Step ("Navigate to intake Page")
    public IntakePage navigateToIntake() {
        ElementsUtils.click(intakeLocator);
        return new IntakePage(driver);
    }
@Step("Expand Catalog Menu")
public NavbarPage catalogDropdown(){
   ElementsUtils.click(catalogParentLocator);
   return this;
}
@Step("Navigate to Catalog List Page")
public CatalogListPage navigateToCatalogList(){
    ElementsUtils.click(catalogListLocator);
    return new CatalogListPage(driver);
}
@Step("Navigate to Procurement Activity Page")
public ProcurementActivityPage navigateToProcurementActivity(){
driver.element().click(procurementActivityLocator);
return new ProcurementActivityPage(driver);
}
    @Step("Navigate to Master Data Page")
    public MasterDataPage navigateToMasterDataPage(){
        driver.element().click(masterDataLocator);
        return new MasterDataPage(driver);
    }
    public ImportSupplierPage navigateToImportSupplierPage(){
     driver.element().click(suppliersParentLocator);
        driver.element().click(allSuppliersLocator);
     return new ImportSupplierPage(driver);
    }
}