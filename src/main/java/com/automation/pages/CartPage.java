package com.automation.pages;

import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;
import java.util.List;

public class CartPage extends BasePage {

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/productTV")
    private WebElement cartTitle;


    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cartBt")
    private WebElement checkoutButton;

    @AndroidFindBy(accessibility = "test-CONTINUE SHOPPING")
    private WebElement continueShoppingButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc='test-Item title']")
    private List<WebElement> cartItemTitles;

    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc='test-Price']")
    private List<WebElement> cartItemPrices;

    @AndroidFindBy(accessibility = "test-Remove")
    private List<WebElement> removeButtons;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/noCartItemTV")
    private WebElement emptyCartMessage;

    public boolean isCartPageDisplayed() {
        try {
            waitForElementToBeVisible(cartTitle);
            return cartTitle.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void proceedToCheckout() {
        clickElement(checkoutButton);
    }

    public void continueShopping() {
        clickElement(continueShoppingButton);
    }

    public int getCartItemCount() {
        return cartItemTitles.size();
    }

    public boolean isCartEmpty() {
        try {
            return isElementPresent(emptyCartMessage);
        } catch (Exception e) {
            return getCartItemCount() == 0;
        }
    }

    public void removeFirstItem() {
        if (!removeButtons.isEmpty()) {
            clickElement(removeButtons.get(0));
        }
    }

    public List<String> getCartItemTitles() {
        return cartItemTitles.stream()
                .map(this::getElementText)
                .collect(java.util.stream.Collectors.toList());
    }
}