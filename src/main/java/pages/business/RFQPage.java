package pages.business;

import Drivers.GUIDriver;
import Utils.FileUtils;
import Utils.actions.ElementsUtils;
import Utils.dataReader.JsonReader;
import Utils.logs.LogsManager;
import org.openqa.selenium.By;
import validations.Validation;
import validations.Verification;

public class RFQPage {
    private final GUIDriver driver;

    public RFQPage(GUIDriver driver) {
        this.driver = driver;
    }

    //Main info Section
    int randomNumber = ElementsUtils.generateRandomNumber(10);
    //Static locators
    private final By projectsDropdownLocator = By.id("react-select-2-input");
    private final By procurementActivityLocator = By.id("react-select-3-input");

    private final By departmentLocator = By.id("react-select-4-input");
    private final By RFQTitleLocator = By.id("Requests for Quotations Title");
    private final By shippingAddressesDropdownLocator = By.id("react-select-5-input");
    private final By shippingAddressOptionLocator = By.id("react-select-5-option-" + randomNumber);
    private final By refernceNumberLocator = By.id("Reference Purchase Number");
    private final By paymentMethodLocator = By.id("react-select-6-input");
    private final By justificationLocator = By.cssSelector("textarea[name=justifications]");
    private final By subContractorLocator = By.name("isSubcontractor");

    //Dates Locators
    private final By closeDatePickerLocator = By.xpath("//input[@name='closeAt']/ancestor::div[contains(@class,'MuiInputBase-root')]//button[@aria-label='Choose date']");
    private final By closeDateValueLocator = By.xpath("//button[text()='28']");
    private final By okButtonLocator = By.xpath("//button[text()='OK']");
    private final By deliveryDatePickerLocator = By.xpath("//input[@name='expectedDeliveryAt']/ancestor::div[contains(@class,'MuiInputBase-root')]//button[@aria-label='Choose date']");
    private final By deliveryDateValueLocator = By.xpath("//button[text()='30']");
    private final By needClarificationCheckboxLocator = By.name("dateIndicator");
    private final By clarificationDatePickerLocator = By.xpath("//input[@name='questionsCloseAt']/ancestor::div[contains(@class,'MuiInputBase-root')]//button[@aria-label='Choose date']");
    private final By clarificationDateValueLocator = By.xpath("//button[text()='25']");
    //Items selection Section
    private final By catalogButtonLocator = By.xpath("//button[contains(.,'Add Catalog item')]");
    private final By customButtonLocator = By.xpath("//button[contains(.,'Add Custom item')]");
    //Catalog item Locators
    int number = 9;
    private final By firstCatalogItemDropdownLocator = By.id("react-select-" + number + "-input");
    String catalogItemOption = JsonReader.getJsonData("catalogItemName1");
    private final By firstCatalogItemValue = By.xpath("//div[@id='react-select-8-listbox']//p[contains(text(),'" + catalogItemOption + "')]");
    private final By catalogItemValue = By.id("react-select-8-option-" + catalogItemOption);
    int rowIndex = 0;

    private final By quantityLocator = By.xpath("//input[@name='items[" + rowIndex + "].quantity']");
    private final By catalogItemDescriptionLocator = By.xpath("//textarea[@name='items[" + rowIndex + "].description']");
    private final By attachmentButtonLocator = By.xpath("//input[@type='file' and @id='file-upload-items[" + rowIndex + "].attachments']");

    //Supply channel Locators
    private final By publicBidLocator = By.cssSelector("input[value='0'][name='bid']");
    private final By supplierBookLocator = By.cssSelector("input[value='2'][name='bid']");
    private final By publicBidAddButtonLocator = By.xpath("//button[text()='Add']");
    String publicCategoryOption = JsonReader.getJsonData("categoryName");
    private final By artLocator = By.xpath("//p[text()='" + publicCategoryOption + "']/preceding-sibling::*//input[@type='checkbox']");
    private final By saveButtonLocator = By.xpath("//button[contains(text(),'Save')]");
    //Action buttons Locators
    private final By saveAsDraftButtonLocator = By.cssSelector("svg[data-testid='SaveIcon']");
    private final By submitButtonLocator = By.xpath("//button[contains(text(),'Create')]");
    private final By cancelButtonLocator = By.xpath("//button[contains(text(),'Cancel')]");

    //Validation message
    private final By requiredTitleLocator = By.xpath("//p[contains(text(),'title')]");

    public RFQPage validation(String expected) {
        String currentURL = driver.browser().getCurrentURL();
        String expectedURL = expected;
        driver.verify().assertEqual(currentURL, expectedURL, "Expected URL: " + expectedURL + ", but got: " + currentURL);
        return this;
    }

    // Dynamic locators for dropdown options
    // Each scoped to its own listbox ID — safe and specific
    private By projectOptionLocator(String text) {
        return By.xpath(
                "//div[@id='react-select-2-listbox']//*[@role='option' and contains(text(),'" + text + "')]"
        );
    }

    private By procurementActivityOptionLocator(String text) {
        return By.xpath(
                "//div[@id='react-select-3-listbox']//*[@role='option' and contains(text(),'" + text + "')]"
        );
    }
    private By departmentOptionLocator(String text) {
        return By.xpath(
                "//div[@id='react-select-4-listbox']//*[@role='option' and contains(text(),'" + text + "')]"
        );
    }

    private By paymentOptionLocator(String text) {
        return By.xpath(
                "//div[@id='react-select-6-listbox']//*[@role='option' and contains(text(),'" + text + "')]"
        );
    }

    private By catalogItemOptionLocator(String text) {
        return By.xpath(
                "//div[@id='react-select-9-listbox']//p[contains(text(),'" + text + "')]"
        );
    }

    private By publishCategoryOptionLocator(String text) {
        return By.xpath("//p[text()='" + text + "']//preceding-sibling::span//input[@type='checkbox']");
    }


    public RFQPage mainInfo(String title, String referenceNumber, String justification, String project, String procurementActivity,String department, String paymentMethod) {
        driver.element().click(projectsDropdownLocator);
        LogsManager.info("Project dropdown opened");
        driver.element().click(projectOptionLocator(project));
        LogsManager.info("Project", projectOptionLocator(project).toString(), "has been selected");

        driver.element().click(procurementActivityLocator);
        LogsManager.info("Procurement Activity dropdown opened");
        driver.element().click(procurementActivityOptionLocator(procurementActivity));
        LogsManager.info("Procurement Activity", procurementActivityOptionLocator(procurementActivity).toString(), "has been selected");
        driver.element().click(departmentLocator);
        LogsManager.info("Department dropdown opened");

        driver.element().click(departmentOptionLocator(department));
        LogsManager.info("Department", departmentOptionLocator(department).toString(), "has been selected");
        driver.element().typing(referenceNumber, refernceNumberLocator);
        LogsManager.info("RFQ reference number entered:", referenceNumber);

        driver.element().typing(title, RFQTitleLocator);
        LogsManager.info("RFQ title entered:", title);
        driver.element().click(shippingAddressesDropdownLocator);
        LogsManager.info("Shipping Addresses dropdown opened");
        driver.element().click(shippingAddressOptionLocator);
        LogsManager.info("Shipping Address", shippingAddressOptionLocator.toString(), "has been selected");

        driver.element().click(paymentMethodLocator);
        LogsManager.info("Payment method dropdown opened");
        driver.element().click(paymentOptionLocator(paymentMethod));
        LogsManager.info("Payment method", paymentOptionLocator(paymentMethod).toString(), "has been selected");
        driver.element().click(closeDatePickerLocator);
        LogsManager.info("Close date picker opened");
        driver.element().click(closeDateValueLocator);
        LogsManager.info("Close date value selected");
        driver.element().click(okButtonLocator);
        LogsManager.info("Close date confirmed");
//        driver.element().waitForElementInvisibility(By.xpath("//div[contains(@class,'MuiPickersPopper-root')]"));
        driver.element().click(deliveryDatePickerLocator);
        LogsManager.info("Delivery date picker opened");
        driver.element().click(deliveryDateValueLocator);
        LogsManager.info("Delivery date value selected");
        LogsManager.info("Delivery date confirmed");
        driver.element().click(needClarificationCheckboxLocator);
        LogsManager.info("Need clarification checkbox selected");
        driver.element().click(clarificationDatePickerLocator);
        LogsManager.info("Clarification date picker opened");
        driver.element().click(clarificationDateValueLocator);
        LogsManager.info("Clarification date value selected");
        driver.element().click(okButtonLocator);
        LogsManager.info("Clarification date confirmed");
        driver.element().typing(justification, justificationLocator);
        LogsManager.info("Justification entered:", justification);
        driver.element().click(subContractorLocator);
        return this;
    }

    public RFQPage itemSelection(String catalogItemName, String quantity, String description) {
        driver.element().click(catalogButtonLocator);
        LogsManager.info("Add Catalog Item button is clicked");
        number += 2;

        driver.element().click(firstCatalogItemDropdownLocator);
        driver.element().typing(catalogItemName,firstCatalogItemDropdownLocator);
        driver.element().click(catalogItemOptionLocator(catalogItemName));
        LogsManager.info("Catalog item", catalogItemName, "selected from dropdown");
        driver.element().typing(quantity, quantityLocator);
        LogsManager.info("Quantity entered:", quantity);
        driver.element().typing(description, catalogItemDescriptionLocator);
        LogsManager.info("Catalog item description entered:", description);
//driver.element().click(attachmentButtonLocator);
//LogsManager.info("Attachment button clicked for item ");
        //driver.element().uploadFile();
        rowIndex++;
        return this;
    }

    public RFQPage supplyChannel(String category) {
        driver.element().click(publicBidLocator);
        driver.element().click(publicBidAddButtonLocator);

        driver.element().click(publishCategoryOptionLocator(category));
        driver.element().click(saveButtonLocator);
        return this;
    }
//TODO:Add project dropdown value from any page after page one

    //TODO:Search
//TODO:Save as a draft
    public RFQDetailsPage saveAsDraftAction() {
        driver.element().click(saveAsDraftButtonLocator);
        return new RFQDetailsPage(driver);
    }

    public RFQDetailsPage submitAction() {
        driver.element().click(submitButtonLocator);
        LogsManager.info("Submit button is clicked and redirected to RFQ details page");
        return new RFQDetailsPage(driver);
    }

    public RFQPage cancelAction() {
        driver.element().click(cancelButtonLocator);
        return this;
    }

    public RFQDetailsPage createDraftWithTitle(String title) {
        driver.element().typing(title, RFQTitleLocator);
        LogsManager.info("RFQ title entered:", title);
        saveAsDraftAction();
        return new RFQDetailsPage(driver);
    }

    //TODO:Draft Request Validation
    public RFQPage emptyDraftValidation(String validation) {
        String actual = driver.element().getText(requiredTitleLocator);

        driver.verify().assertEqual(actual, validation, "expected result is" + validation + "but actual is" + actual);
    return this;}


}
