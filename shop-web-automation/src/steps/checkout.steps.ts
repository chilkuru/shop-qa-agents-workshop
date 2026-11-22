import { expect } from '@playwright/test';
import { Then, When } from '../fixtures/test.js';
import { fixtures } from '../fixtures/contractFixtures.js';
import type { CheckoutPage } from '../pages/CheckoutPage.js';
import type { OrdersPage } from '../pages/OrdersPage.js';
import type { ScenarioState } from '../fixtures/test.js';

async function checkOutWith(
  cardKey: string,
  checkoutPage: CheckoutPage,
  ordersPage: OrdersPage,
  state: ScenarioState
): Promise<void> {
  // Baseline so "no order is placed" holds on an account that already has orders.
  await ordersPage.open();
  state.orderCountBefore = await ordersPage.rows.count();

  await checkoutPage.open();
  await checkoutPage.submit({
    shippingName: fixtures.shipping.name,
    shippingAddress: fixtures.shipping.address,
    card: fixtures.card(cardKey),
  });
}

When('I check out with the approved card', async ({ checkoutPage, ordersPage, state }) => {
  await checkOutWith('approved', checkoutPage, ordersPage, state);
});

When('I check out with the declined card', async ({ checkoutPage, ordersPage, state }) => {
  await checkOutWith('declined', checkoutPage, ordersPage, state);
});

Then('my order is confirmed', async ({ checkoutPage }) => {
  await expect(checkoutPage.confirmationRoot).toBeVisible();
});

Then('I am given an order number', async ({ checkoutPage }) => {
  await expect(checkoutPage.confirmationOrderNumber).toHaveText(/\S+/);
});

Then('the payment is declined', async ({ checkoutPage }) => {
  await expect(checkoutPage.error).toContainText(/declined/i);
});

Then('no order is placed', async ({ ordersPage, state }) => {
  await ordersPage.open();
  await expect(ordersPage.rows).toHaveCount(state.orderCountBefore!);
});
