package pages.business;

import Drivers.GUIDriver;
import Utils.actions.BrowserUtils;
import Utils.actions.ElementsUtils;
import Utils.dataReader.PropertyReader;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    GUIDriver driver;

    public LoginPage(GUIDriver driver) {
        this.driver = driver;
    }

    private final By emailLocator = By.id("E-mail or phone number");
    private final By passwordLocator = By.id("outlined-adornment-password");
    private final By rememberMeLoctor = By.name("rememberMe");
    private final By loginLocator = By.xpath("//button[@type='submit']");
    private final By numberLocator = By.id("phone-input");
    private final By countryDropdownLocator = By.xpath("//div[@class='selected-flag']");
    private final By searchCodeLocator = By.xpath("//input[@type='search']");
    private final By selectEgyptCodeLocator = By.xpath("//li[@data-country-code='eg']");

    @Step("Login with email: {email} and password: {password}")
    public DashboardPage loginWithEmail(String email, String password) {

        driver.element().typing(email, emailLocator);
        //ElementsUtils.typing(email,emailLocator);
        driver.element().typing(password, passwordLocator);
        //ElementsUtils.typing(password,passwordLocator);
        driver.element().click(rememberMeLoctor);
        String urlBeforeLogin = driver.browser().getCurrentURL(); // ✅ capture before click
        driver.element().click(loginLocator);
        driver.browser().waitForURLToChange(urlBeforeLogin);      // ✅ wait until it changes

        return new DashboardPage(driver);

    }

    @Step("Login with phone number: {phoneNumber} and password: {password}")
    public DashboardPage loginWithPhoneNumber(String phoneNumber, String password) {
        //BrowserUtils.NavigateToURL(driver.get(), PropertyReader.getProperty("businessURL"));

        ElementsUtils.click(countryDropdownLocator);
        ElementsUtils.typing("Egypt", searchCodeLocator);
        ElementsUtils.click(selectEgyptCodeLocator);
        ElementsUtils.typing(phoneNumber, numberLocator);
        ElementsUtils.typing(password, passwordLocator);
        ElementsUtils.click(loginLocator);
        return new DashboardPage(driver);

    }


}
