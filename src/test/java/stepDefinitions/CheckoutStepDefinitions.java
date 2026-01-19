
package stepDefinitions;

import com.automation.pages.CartPage;
import com.automation.pages.CheckoutPage;
import com.automation.utils.DataProviderUtil;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class CheckoutStepDefinitions {
    private CartPage cartPage;
    private CheckoutPage checkoutPage;

    @When("the user proceeds to checkout")
    public void proceeds_to_checkout() {
        cartPage = new CartPage();
        cartPage.proceedToCheckout();
    }

    @When("the user fills shipping information with {string}, {string}, {string}, {string}, {string}")
    public void fills_shipping_info(String fullName,
                                                    String address, String city, String zipCode, String country) {
        checkoutPage = new CheckoutPage();
        checkoutPage.fillShippingInformation(fullName, address, city, zipCode, country);
    }

    @When("the user proceeds to payment")
    public void proceeds_to_payment() {
        checkoutPage = new CheckoutPage();
        checkoutPage.proceedToPayment();
    }


    @When("the user fills payment information using data set {int}")
    public void fill_payment_info_data_set(int dataIndex) {
        checkoutPage = new CheckoutPage();

        String[] paymentData = DataProviderUtil.getPaymentDataByIndex(dataIndex);
        checkoutPage.fillPaymentInformation(
                paymentData[0],
                paymentData[1],
                paymentData[2],
                paymentData[3]
        );
    }

    @When("the user fills payment information")
    public void fill_payment_info_manual() {
        checkoutPage = new CheckoutPage();
        // Using default payment information
        checkoutPage.fillPaymentInformation("Satoshi Nakamoto", "4111111111111111", "12/25", "123");
    }

    @When("the user reviews the order")
    public void review_order() {
        checkoutPage = new CheckoutPage();
        checkoutPage.reviewOrder();
    }

    @When("the user places the order")
    public void places_order() {
        checkoutPage = new CheckoutPage();
        checkoutPage.placeOrder();
    }

    @Then("the checkout page should be displayed")
    public void veify_checkout_page() {
        checkoutPage = new CheckoutPage();
        Assert.assertTrue(checkoutPage.isCheckoutPageDisplayed(), "Checkout page is not displayed");
    }

    @Then("the cart should contain the selected product")
    public void verify_cart_product() {
        cartPage = new CartPage();
        Assert.assertFalse(cartPage.isCartEmpty(), "Cart is empty");
        Assert.assertTrue(cartPage.getCartItemCount() > 0, "No items in cart");
    }

    @Then("the order should be completed successfully")
    public void verify_order_completed() {
        checkoutPage = new CheckoutPage();
        Assert.assertTrue(checkoutPage.isOrderCompleted(), "Order was not completed successfully");
        checkoutPage.continueShopping();
    }
}