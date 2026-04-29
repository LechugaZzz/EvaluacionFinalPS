package edu.pe.cibertec.pages;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class ShippingPage {

    private AndroidDriver driver;

    @AndroidFindBy(id = "edu.pe.cibertec.shoppingcart:id/input_address")
    private WebElement addressInput;

    @AndroidFindBy(id = "edu.pe.cibertec.shoppingcart:id/input_city")
    private WebElement cityInput;

    @AndroidFindBy(id = "edu.pe.cibertec.shoppingcart:id/input_zip")
    private WebElement zipInput;

    @AndroidFindBy(id = "edu.pe.cibertec.shoppingcart:id/btn_confirm_purchase")
    private WebElement confirmButton;

    @AndroidFindBy(id = "edu.pe.cibertec.shoppingcart:id/success_message")
    private WebElement successMessage;

    @AndroidFindBy(id = "edu.pe.cibertec.shoppingcart:id/error_address_required")
    private WebElement addressErrorMessage;

    public ShippingPage(AndroidDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public void enterShippingData(String address, String city, String zip) {
        addressInput.clear();
        addressInput.sendKeys(address);
        cityInput.clear();
        cityInput.sendKeys(city);
        zipInput.clear();
        zipInput.sendKeys(zip);
    }

    public void leaveShippingDataEmpty() {
        addressInput.clear();
        cityInput.clear();
        zipInput.clear();
    }

    public void clickConfirmPurchase() {
        confirmButton.click();
    }

    public boolean isSuccessMessageDisplayed() {
        return successMessage.isDisplayed();
    }

    public boolean isAddressErrorMessageDisplayed() {
        return addressErrorMessage.isDisplayed();
    }
}