package pages.business;

import Drivers.GUIDriver;
import Utils.logs.LogsManager;
import org.openqa.selenium.By;

public class CreateCatalogItemPage {
    GUIDriver driver;
    //Static Locators
    private final By itemCodeLocator = By.cssSelector("input[name='item_code']");
    private final By itemNameLocator = By.cssSelector("input[name='name']");
    private final By itemNameARLocator = By.cssSelector("input[name='name_ar']");
    private final By categoryCodeLocator = By.id("react-select-2-input");
    private final By categoryDescriptionLocator = By.id("react-select-3-input");
    private final By productHierarchyLocator = By.id("react-select-4-input");
    private final By productHierarchyDescriptionLocator = By.id("react-select-5-input");
    private final By plantLocator = By.id("react-select-6-input");
    private final By UOMLocator = By.id("react-select-7-input");
    private final By leadTimeLocator = By.xpath("//p[contains(text(),'Stock')]/preceding::input[@type='number']");
    private final By stockLocator = By.xpath("//p[contains(text(),'Stock')]/following::input[@type='number']");
    private final By priceLocator = By.xpath("//p[contains(text(),'Price')]/following::input[@type='number']");
    private final By descriptionLocator = By.cssSelector("textArea[name='description']");
    //Action Buttons
    private final By submitButtonLocator = By.xpath("//button[contains(text(),'Create')]");
    private final By cancelButtonLocator = By.xpath("//button[contains(text(),'Cancel')]");
    private final By deactivateButtonLocator = By.xpath("//span[@aria-label='Click to deactivate']");
    private final By activateButtonLocator = By.xpath("//span[@aria-label='Click to activate']");

    //DynamicLocators
    private final By categoryCodeValueLocator(String text) {
        return By.xpath("//div[@id='react-select-2-listbox']//*[contains(text(),'" + text + "')]");
    }

    private final By categoryDescriptionValueLocator(String text) {
        return By.xpath("//div[@id='react-select-3-listbox']//*[contains(text(),'" + text + "')]");
    }

    private final By productHierarchyValueLocator(String text) {
        return By.xpath("//div[@id='react-select-4-listbox']//*[contains(text(),'" + text + "')]");
    }

    private final By productHierarchyDescriptionValueLocator(String text) {
        return By.xpath("//div[@id='react-select-5-listbox']//*[contains(text(),'" + text + "')]");
    }

    private final By plantValueLocator(String text) {
        return By.xpath("//div[@id='react-select-6-listbox']//*[contains(text(),'" + text + "')]");
    }

    private final By UOMValueLocator(String text) {
        return By.xpath("//div[@id='react-select-7-listbox']//*[contains(text(),'" + text + "')]");
    }

    public CreateCatalogItemPage(GUIDriver driver) {
        this.driver = driver;
    }

    public CreateCatalogItemPage validateCreateItemPageURL(String expectedURL) {
        String currentURL = driver.browser().getCurrentURL();
        driver.verify().assertEqual(currentURL, expectedURL, "Current URL:" + currentURL);
        LogsManager.info("URL Checked:Expected:" + expectedURL + "Actual:" + currentURL + "");
        return new CreateCatalogItemPage(driver);
    }
    public CreateCatalogItemPage deactivateItem(){
        driver.element().click(deactivateButtonLocator);
    return this;}


    public CatalogItemDetailsPage createItemWithRequiredFields(String itemCode, String name, String categoryCode, String productHierarchyDescription, String plant, String UOM) {
        driver.element().typing(itemCode, itemCodeLocator);
        LogsManager.info("Item Code Entered:" + itemCode);
        driver.element().typing(name, itemNameLocator);
        LogsManager.info("Item Name Entered:" + name);
        //TODO:Category Selection

        driver.element().click(categoryCodeLocator);
        LogsManager.info("Category code dropdown is clicked");
        driver.element().click(categoryCodeValueLocator(categoryCode));
        LogsManager.info("Category code is selected: " + categoryCode);
       /* driver.element().click(categoryDescriptionLocator);
        LogsManager.info("Category description dropdown is clicked");
        driver.element().click(categoryDescriptionValueLocator(categoryDescription));
        LogsManager.info("Category description is selected: " + categoryDescription);
*/

        //TODO:Product Hierarchy Selection


        /*driver.element().click(productHierarchyLocator);
        LogsManager.info("Product hierarchy dropdown is clicked");
        driver.element().click(productHierarchyValueLocator(productHierarchy));
        LogsManager.info("Product hierarchy code is selected: " + productHierarchy);*/
        driver.element().click(productHierarchyDescriptionLocator);
        LogsManager.info("Product hierarchy description dropdown is clicked");

        driver.element().click(productHierarchyDescriptionValueLocator(productHierarchyDescription));
        LogsManager.info("ProductHirerachy description is selected: " + productHierarchyDescription);

        driver.element().click(plantLocator);
        LogsManager.info("Plant dropdown is clicked");
        driver.element().click(plantValueLocator(plant));
        LogsManager.info("Plant is selected:" + plant);
        driver.element().click(UOMLocator);
        LogsManager.info("UOM dropdown is clicked");
        driver.element().click(UOMValueLocator(UOM));
        LogsManager.info("UOM is selected:" + UOM);
        driver.element().click(submitButtonLocator);
        return new CatalogItemDetailsPage(driver);

    }
    public CatalogItemDetailsPage createItemWithAllFields(String itemCode, String name, String nameAR, String categoryCode, String productHierarchyDescription, String plant, String UOM, String stock, String leadTime, String price) {
        driver.element().typing(itemCode, itemCodeLocator);
        LogsManager.info("Item Code Entered:" + itemCode);
        driver.element().typing(name, itemNameLocator);
        LogsManager.info("Item Name Entered:" + name);
        driver.element().typing(nameAR,itemNameARLocator);
        //TODO:Category Selection

        driver.element().click(categoryCodeLocator);
        LogsManager.info("Category code dropdown is clicked");
        driver.element().click(categoryCodeValueLocator(categoryCode));
        LogsManager.info("Category code is selected: " + categoryCode);
        driver.element().click(productHierarchyDescriptionLocator);
        LogsManager.info("Product hierarchy description dropdown is clicked");

        driver.element().click(productHierarchyDescriptionValueLocator(productHierarchyDescription));
        LogsManager.info("ProductHirerachy description is selected: " + productHierarchyDescription);

        driver.element().click(plantLocator);
        LogsManager.info("Plant dropdown is clicked");
        driver.element().click(plantValueLocator(plant));
        LogsManager.info("Plant is selected:" + plant);
        driver.element().click(UOMLocator);
        LogsManager.info("UOM dropdown is clicked");
        driver.element().click(UOMValueLocator(UOM));
        LogsManager.info("UOM is selected:" + UOM);
        driver.element().typing(stock, stockLocator);
        LogsManager.info("Stock is entered:" + stock);
        driver.element().typing(leadTime, leadTimeLocator);
        LogsManager.info("LeadTime is entered:" + leadTime);
        driver.element().typing(price, priceLocator);

        driver.element().click(submitButtonLocator);


        return new CatalogItemDetailsPage(driver);

    }
}
