package com.shop.mobile.screens;

public class ConfirmationScreen extends BaseScreen {

    public boolean isShown() {
        return appears("confirmation-screen");
    }

    public String status() {
        waitUntilGone("confirmation-loading");
        return textOf("confirmation-status");
    }

    public String orderNumber() {
        waitUntilGone("confirmation-loading");
        return textOf("confirmation-order-number").trim();
    }
}
