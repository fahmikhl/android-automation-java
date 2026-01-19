package com.automation.pages;

import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

public class MenuPage extends BasePage {

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/menuIV")
    private WebElement menuIcon;

    @AndroidFindBy(xpath = "//*[@text='Log In']")
    private WebElement loginMenuItem;

    @AndroidFindBy(xpath = "//*[@text='Catalog']")
    private WebElement catalogMenuItem;

    @AndroidFindBy(xpath = "//*[@text='WebView']")
    private WebElement webviewMenuItem;

    @AndroidFindBy(xpath = "//*[@text='Reset App State']")
    private WebElement resetAppMenuItem;

    public void openMenu() {
        clickElement(menuIcon);
        try {
            Thread.sleep(1000); // Wait for menu animation
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void clickLogin() {
        openMenu();
        clickElement(loginMenuItem);
    }


    public void clickCatalog() {
        openMenu();
        clickElement(catalogMenuItem);
    }

    public boolean isLoginVisible() {
        try {
            openMenu();
            return isElementPresent(loginMenuItem);
        } catch (Exception e) {
            return false;
        }
    }
}