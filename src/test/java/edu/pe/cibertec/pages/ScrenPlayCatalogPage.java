package edu.pe.cibertec.pages;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class ScrenPlayCatalogPage {

    private AndroidDriver driver;

    @AndroidFindBy(id = "edu.pe.cibertec.shoppingcart:id/product_list")
    private WebElement productList;

    @AndroidFindBy(id = "edu.pe.cibertec.shoppingcart:id/search_input")
    private WebElement searchInput;

    @AndroidFindBy(id = "edu.pe.cibertec.shoppingcart:id/search_button")
    private WebElement searchButton;

    @AndroidFindBy(id = "edu.pe.cibertec.shoppingcart:id/filter_category")
    private WebElement filterCategory;

    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='edu.pe.cibertec.shoppingcart:id/product_name']")
    private List<WebElement> productNames;

    @AndroidFindBy(id = "edu.pe.cibertec.shoppingcart:id/catalog_title")
    private WebElement catalogTitle;

    public ScrenPlayCatalogPage(AndroidDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public boolean isProductListVisible() {
        return productList.isDisplayed();
    }

    public void searchProduct(String productName) {
        searchInput.clear();
        searchInput.sendKeys(productName);
        searchButton.click();
    }

    public boolean areProductsContaining(String keyword) {
        for (WebElement product : productNames) {
            if (!product.getText().toLowerCase().contains(keyword.toLowerCase())) {
                return false;
            }
        }
        return !productNames.isEmpty();
    }

    public void filterByCategory(String category) {
        filterCategory.click();
        driver.findElement(
                io.appium.java_client.AppiumBy.androidUIAutomator(
                        "new UiSelector().text(\"" + category + "\")"
                )
        ).click();
    }

    public boolean areProductsFromCategory(String category) {
        List<WebElement> categoryLabels = driver.findElements(
                io.appium.java_client.AppiumBy.androidUIAutomator(
                        "new UiSelector().resourceId(\"edu.pe.cibertec.shoppingcart:id/product_category\")"
                )
        );
        for (WebElement label : categoryLabels) {
            if (!label.getText().equalsIgnoreCase(category)) {
                return false;
            }
        }
        return !categoryLabels.isEmpty();
    }

    public boolean isCatalogDisplayed() {
        return catalogTitle.isDisplayed();
    }
}