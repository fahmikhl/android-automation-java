package com.automation.pages;

import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;
import java.util.List;

public class ProductPage extends BasePage {

    @AndroidFindBy(accessibility = "View menu")
    private WebElement menuButton;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cartIV")
    private WebElement cartButton;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/productTV")
    private WebElement productsTitle;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/productRV")
    private List<WebElement> productItems;

    @AndroidFindBy(accessibility = "Sauce Lab Back Packs")
    private WebElement backpackItem;

    @AndroidFindBy(accessibility = "Sauce Lab Bike Light")
    private WebElement bikeLightItem;

    @AndroidFindBy(accessibility = "Sauce Lab Bolt T-Shirt")
    private WebElement boltTshirtItem;

    @AndroidFindBy(accessibility = "Sauce Lab Fleece Jacket")
    private WebElement fleeceJacketItem;

    @AndroidFindBy(accessibility = "Sauce Lab Onesie")
    private WebElement onesieItem;

    @AndroidFindBy(accessibility = "Sauce Lab Red T-Shirt")
    private WebElement redTshirtItem;

    public boolean isProductsPageDisplayed() {
        try {
            waitForElementToBeVisible(productsTitle);
            return productsTitle.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getProductsTitle() {
        return getElementText(productsTitle);
    }

    public void clickBackpack() {
        clickElement(backpackItem);
    }

    public void clickBikeLight() {
        clickElement(bikeLightItem);
    }

    public void clickBoltTshirt() {
        clickElement(boltTshirtItem);
    }

    public void openMenu() {
        clickElement(menuButton);
    }

    public void openCart() {
        clickElement(cartButton);
    }

    public int getProductCount() {
        return productItems.size();
    }

    public List<WebElement> getAllProducts() {
        return productItems;
    }
}