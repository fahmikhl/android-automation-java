package com.automation.pages;

import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

public class CheckoutPage extends BasePage {

    // Checkout Information Form

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/fullNameET")
    private WebElement fullNameField;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/address1ET")
    private WebElement addressField;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cityET")
    private WebElement cityField;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/zipET")
    private WebElement zipCodeField;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/countryET")
    private WebElement countryField;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/paymentBtn")
    private WebElement toPaymentButton;

    // Checkout Payment Page
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/nameET")
    private WebElement cardHolderNameField;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cardNumberET")
    private WebElement cardNumberField;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/expirationDateET")
    private WebElement expirationDateField;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/securityCodeET")
    private WebElement securityCodeField;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/paymentBtn")
    private WebElement reviewOrderButton;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/billingAddressCB")
    private WebElement billingAddressCheck;

    // Checkout Review Order Page
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/paymentBtn")
    private WebElement placeOrderButton;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/checkoutTitleTV")
    private WebElement checkoutTitle;

    // Checkout Completion Page
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/completeTV")
    private WebElement checkoutCompleteTitle;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/shoopingBt")
    private WebElement continueShoppingButton;

    public boolean isCheckoutPageDisplayed() {
        try {
            waitForElementToBeVisible(checkoutTitle);
            return checkoutTitle.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void fillShippingInformation(String fullName, String address,
                                        String city, String zipCode, String country) {
        System.out.println("Filling shipping information...");

        waitForElementToBeVisible(fullNameField);
        fullNameField.clear();
        fullNameField.sendKeys(fullName);

        addressField.clear();
        addressField.sendKeys(address);

        cityField.clear();
        cityField.sendKeys(city);

        zipCodeField.clear();
        zipCodeField.sendKeys(zipCode);

        countryField.clear();
        countryField.sendKeys(country);
    }

    public void proceedToPayment() {
        clickElement(toPaymentButton);
    }

    public void fillPaymentInformation(String cardHolderName, String cardNumber,
                                       String expirationDate, String securityCode) {
        System.out.println("Filling payment information...");

        waitForElementToBeVisible(cardHolderNameField);
        cardHolderNameField.clear();
        cardHolderNameField.sendKeys(cardHolderName);

        cardNumberField.clear();
        cardNumberField.sendKeys(cardNumber);

        expirationDateField.clear();
        expirationDateField.sendKeys(expirationDate);

        securityCodeField.clear();
        securityCodeField.sendKeys(securityCode);
    }

    public void reviewOrder() {
        clickElement(reviewOrderButton);
    }

    public void placeOrder() {
        waitForElementToBeVisible(placeOrderButton);
        clickElement(placeOrderButton);
    }

    public boolean isOrderCompleted() {
        try {
            waitForElementToBeVisible(checkoutCompleteTitle);
            return checkoutCompleteTitle.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void continueShopping() {
        try {
            waitForElementToBeVisible(continueShoppingButton);
            clickElement(continueShoppingButton);
            Thread.sleep(2000);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

}