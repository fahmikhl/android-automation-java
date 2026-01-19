package stepDefinitions;

import com.automation.pages.ProductPage;
import com.automation.pages.ProductDetailsPage;
import com.automation.pages.CartPage;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class ProductStepDefinitions {

    private ProductPage productsPage;
    private ProductDetailsPage productDetailsPage;
    private CartPage cartPage;

    @Given("the user is on the products page")
    public void verify_products_page() {
        productsPage = new ProductPage();
        Assert.assertTrue(productsPage.isProductsPageDisplayed(), "Products page is not displayed");
    }

    @When("the user clicks on the {string} product")
    public void click_on_the_product(String productName) {
        switch (productName.toLowerCase()) {
            case "backpack":
                productsPage.clickBackpack();
                break;
            case "bike light":
                productsPage.clickBikeLight();
                break;
            case "bolt t-shirt":
                productsPage.clickBoltTshirt();
                break;
            default:
                throw new RuntimeException("Product not found: " + productName);
        }
    }

    @Then("the product details page should be displayed")
    public void veirfy_product_details_page() {
        productDetailsPage = new ProductDetailsPage();
        Assert.assertTrue(productDetailsPage.isProductDetailsPageDisplayed(),
                "Product details page is not displayed");
    }

    @And("the user adds the product to cart")
    public void add_product_to_cart() {
        productDetailsPage.addToCart();
    }

    @Then("the product should be added to cart successfully")
    public void verify_product_added_to_cart() {
        // Verify that the Remove button is now visible (indicating item was added)
        Assert.assertTrue(productDetailsPage.isCartCircleIconDisplayed(),
                "Product was not added to cart");
    }

    @When("the user opens the cart")
    public void the_user_opens_the_cart() {
        productDetailsPage.openCart();
    }

    @Then("the cart page should be displayed")
    public void verify_cart_page_displayed() {
        CartPage cartPage = new CartPage();
        Assert.assertTrue(cartPage.isCartPageDisplayed(), "Cart page is not displayed");
    }


    @Then("the cart should contain {int} item(s)")
    public void verify_cart_items(int expectedCount) {
        cartPage = new CartPage();
        Assert.assertEquals(cartPage.getCartItemCount(), expectedCount,
                "Cart does not contain expected number of items");
    }

    @Then("the products page should be displayed")
    public void verify_products_displayed() {
        Assert.assertTrue(productsPage.isProductsPageDisplayed(), "Products page is not displayed");
    }

    @When("the user removes the product from cart")
    public void remove_product_from_cart() {
        cartPage.removeFirstItem();
    }

    @Then("the cart should be empty")
    public void verify_cart_empty() {
        Assert.assertEquals(cartPage.getCartItemCount(), 0, "Cart is not empty");
    }
}