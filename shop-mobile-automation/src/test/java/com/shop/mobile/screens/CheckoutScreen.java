package com.shop.mobile.screens;

import com.shop.mobile.fixtures.Fixtures;
import io.qameta.allure.Step;
import org.openqa.selenium.WebElement;

public class CheckoutScreen extends BaseScreen {

    public void awaitScreen() {
        visible("checkout-screen");
    }

    @Step("Place the order with shipping and card details")
    public void placeOrder(Fixtures.Shipping shipping, Fixtures.Card card) {
        awaitScreen();
        fill("shipping-name-input", shipping.name());
        fill("shipping-address-input", shipping.address());
        fill("card-number-input", card.number());
        fill("card-expiry-input", card.expiry());
        fill("card-cvc-input", card.cvc());
        hideKeyboard();
        scrollIntoView("place-order-button").click();
    }

    public boolean showsError() {
        return appears("checkout-error");
    }

    private void fill(String testId, String value) {
        WebElement input = scrollIntoView(testId);
        input.click();
        input.clear();
        input.sendKeys(value);
    }
}
