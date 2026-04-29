package edu.pe.cibertec.pages;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class ProfilePage {

    private AndroidDriver driver;

    @AndroidFindBy(id = "edu.pe.cibertec.shoppingcart:id/btn_user_menu")
    private WebElement userMenuButton;

    @AndroidFindBy(id = "edu.pe.cibertec.shoppingcart:id/btn_logout")
    private WebElement logoutButton;

    @AndroidFindBy(id = "edu.pe.cibertec.shoppingcart:id/tv_username")
    private WebElement usernameLabel;

    @AndroidFindBy(id = "edu.pe.cibertec.shoppingcart:id/login_screen")
    private WebElement loginScreen;

    public ProfilePage(AndroidDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public void clickUserMenu() {
        userMenuButton.click();
    }

    public void clickLogout() {
        logoutButton.click();
    }

    public boolean isLogoutButtonVisible() {
        try {
            return logoutButton.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getCurrentUsername() {
        return usernameLabel.getText();
    }

    public boolean isLoginScreenDisplayed() {
        try {
            return loginScreen.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}