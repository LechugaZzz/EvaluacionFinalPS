package edu.pe.cibertec.pages;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage {

    private AndroidDriver driver;

    @AndroidFindBy(id = "edu.pe.cibertec.shoppingcart:id/btn_checkout")
    private WebElement checkoutButton;

    @AndroidFindBy(id = "edu.pe.cibertec.shoppingcart:id/empty_cart_message")
    private WebElement emptyCartMessage;

    @AndroidFindBy(id = "edu.pe.cibertec.shoppingcart:id/cart_item_list")
    private WebElement cartItemList;

    public CheckoutPage(AndroidDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public void clickCheckoutButton() {
        checkoutButton.click();
    }

    public boolean isEmptyCartMessageDisplayed() {
        return emptyCartMessage.isDisplayed();
    }

    public boolean isCartItemListDisplayed() {
        return cartItemList.isDisplayed();
    }
}