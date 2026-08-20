package pages.business;

import Drivers.GUIDriver;
import Utils.logs.LogsManager;
import org.openqa.selenium.By;

public class ImportSupplierPage {
GUIDriver driver;

    public ImportSupplierPage(GUIDriver driver) {
        this.driver = driver;
    }
 private final By importSupplierButton=By.xpath("//button[contains(text(),'Import')]");
    private final By importSupplierFileInput=By.id("file-upload-file");
    private final By downloadTemplateButton=By.xpath("//button[contains(text(),'Download')]");
    private final By submitImportButton=By.xpath("//button[contains(.,'Cancel')]/following-sibling::button[contains(.,'Import Suppliers')]");

public ImportSupplierPage clickImportSupplierButton() {
driver.element().click(importSupplierButton);
    LogsManager.info("Clicked on Import Supplier Button");
    return this;
}
public ImportSupplierPage importSupplier(String filePath){
driver.element().uploadFile("importSupplierFile",importSupplierFileInput);

    LogsManager.info("Imported supplier file: " + filePath);
   driver.element().click(submitImportButton);
    return this;
}
}
