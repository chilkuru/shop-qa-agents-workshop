package com.shop.mobile.steps;

import com.shop.mobile.context.ScenarioContext;
import com.shop.mobile.fixtures.Fixtures;
import com.shop.mobile.screens.CartScreen;
import com.shop.mobile.screens.CheckoutScreen;
import com.shop.mobile.screens.ConfirmationScreen;
import com.shop.mobile.support.ShopApi;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.assertj.core.api.Assertions.assertThat;

public class CheckoutSteps {

    private final ShopApi shop;
    private final CartScreen cart;
    private final CheckoutScreen checkout;
    private final ConfirmationScreen confirmation;
    private final ScenarioContext context;

    public CheckoutSteps(ShopApi shop, CartScreen cart, CheckoutScreen checkout,
                         ConfirmationScreen confirmation, ScenarioContext context) {
        this.shop = shop;
        this.cart = cart;
        this.checkout = checkout;
        this.confirmation = confirmation;
        this.context = context;
    }

    @When("I check out with the approved card")
    public void iCheckOutWithTheApprovedCard() {
        checkOutWith("approved");
    }

    @When("I check out with the declined card")
    public void iCheckOutWithTheDeclinedCard() {
        checkOutWith("declined");
    }

    @Then("my order is confirmed")
    public void myOrderIsConfirmed() {
        assertThat(confirmation.isShown()).as("confirmation screen shown").isTrue();
        assertThat(confirmation.status()).isEqualTo("CONFIRMED");
    }

    @Then("I am given an order number")
    public void iAmGivenAnOrderNumber() {
        assertThat(confirmation.orderNumber()).isNotBlank();
    }

    @Then("the payment is declined")
    public void thePaymentIsDeclined() {
        assertThat(checkout.showsError()).as("payment error shown").isTrue();
    }

    @Then("no order is placed")
    public void noOrderIsPlaced() {
        assertThat(shop.orderCount(context.currentUserEmail()))
                .isEqualTo(context.baselineOrderCount());
    }

    private void checkOutWith(String cardName) {
        context.baselineOrderCount(shop.orderCount(context.currentUserEmail()));
        cart.open();
        cart.proceedToCheckout();
        checkout.placeOrder(Fixtures.shipping(), Fixtures.card(cardName));
    }
}
