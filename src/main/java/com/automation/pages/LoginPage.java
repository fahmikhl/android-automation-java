package com.automation.pages;

import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

public class LoginPage extends BasePage {

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/nameET")
    private WebElement usernameField;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/passwordET")
    private WebElement passwordField;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/loginBtn")
    private WebElement loginButton;

    @AndroidFindBy(xpath = "//*[@text='Username is required']")
    private WebElement usernameErrorMessage;

    @AndroidFindBy(xpath = "//*[@text='Password is required']")
    private WebElement passwordErrorMessage;

    @AndroidFindBy(xpath = "//*[contains(@text, 'Username and password do not match')]")
    private WebElement invalidCredentialsError;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/loginTV")
    private WebElement loginPageTitle;

    public boolean isLoginPageDisplayed() {
        try {
            waitForElementToBeVisible(loginPageTitle);
            return loginPageTitle.isDisplayed() && usernameField.isDisplayed();
        } catch (Exception e) {
            System.out.println("Login page not displayed: " + e.getMessage());
            return false;
        }
    }

    public void enterUsername(String username) {
        waitForElementToBeVisible(usernameField);
        usernameField.clear();
        usernameField.sendKeys(username);
    }

    public void enterPassword(String password) {
        waitForElementToBeVisible(passwordField);
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    public void clickLogin() {
        clickElement(loginButton);
    }

    public void login(String username, String password) {
        System.out.println("Logging in with: " + username);
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    public boolean isInvalidCredentialsErrorDisplayed() {
        return isElementPresent(invalidCredentialsError);
    }
}