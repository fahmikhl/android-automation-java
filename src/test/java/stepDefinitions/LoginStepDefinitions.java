package stepDefinitions;

import com.automation.pages.LoginPage;
import com.automation.pages.MenuPage;
import com.automation.pages.ProductPage;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class LoginStepDefinitions {
    private LoginPage loginPage;
    private MenuPage menuPage;
    private ProductPage productPage;

    @Given("the user opens the menu")
    public void navigate_to_menu() {
        menuPage = new MenuPage();
        menuPage.openMenu();
    }

    @Given("the user is logged in with username {string} and password {string}")
    public void login_with_credentials(String username, String password) {
        menuPage = new MenuPage();
        if (menuPage.isLoginVisible()) {
            menuPage.clickLogin();
            loginPage = new LoginPage();
            loginPage.login(username, password);
            try {
                Thread.sleep(2000); // Wait for login to complete
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    @When("the user clicks on login from menu")
    public void click_login_menu() {
        menuPage = new MenuPage();
        menuPage.clickLogin();
    }

    @When("the user enters username {string} and password {string}")
    public void fill_credentials(String username, String password) {
        loginPage = new LoginPage();
        loginPage.login(username, password);
    }

    @When("the user clicks login button")
    public void clcik_login_button() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Then("the login page should be displayed")
    public void verify_login_page_displayed() {
        loginPage = new LoginPage();
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Login page is not displayed");
    }

    @Then("the user should be logged in successfully")
    public void verify_user_logged_in_successfully() {
        productPage = new ProductPage();
        Assert.assertTrue(productPage.isProductsPageDisplayed(), "User is not logged in successfully");
    }

    @Then("an error message should be displayed")
    public void verify_error_message_displayed() {
        loginPage = new LoginPage();
        Assert.assertTrue(loginPage.isInvalidCredentialsErrorDisplayed(), "Error message is not displayed");
    }
}