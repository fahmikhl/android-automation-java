package com.automation.pages;

import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

public class ProductDetailsPage extends BasePage {

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/productTV")
    private WebElement productTitle;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/descTV")
    private WebElement productDescription;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/productIV")
    private WebElement productImage;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/priceTV")
    private WebElement productPrice;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cartBt")
    private WebElement addToCartButton;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cartCircleRL")
    private WebElement cartCircleIcon;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cartIV")
    private WebElement cartIcon;

    public boolean isProductDetailsPageDisplayed() {
        try {
            waitForElementToBeVisible(productTitle);
            return productTitle.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getProductDescription() {
        return getElementText(productDescription);
    }

    public String getProductPrice() {
        return getElementText(productPrice);
    }

    public void addToCart() {
        clickElement(addToCartButton);
    }

    public void openCart() {
        clickElement(cartIcon);
    }

    public boolean isAddToCartButtonVisible() {
        try {
            waitForElementToBeVisible(addToCartButton);
            return addToCartButton.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isCartCircleIconDisplayed() {
        try {
            waitForElementToBeVisible(cartCircleIcon);
            return cartCircleIcon.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}