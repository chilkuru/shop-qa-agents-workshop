import type { Locator } from '@playwright/test';
import { BasePage } from './BasePage.js';

export interface CheckoutDetails {
  shippingName: string;
  shippingAddress: string;
  card: { number: string; expiry: string; cvc: string };
}

export class CheckoutPage extends BasePage {
  get root(): Locator {
    return this.byTestId('checkout-page');
  }

  get error(): Locator {
    return this.byTestId('checkout-error');
  }

  get confirmationRoot(): Locator {
    return this.byTestId('confirmation-page');
  }

  get confirmationOrderNumber(): Locator {
    return this.byTestId('confirmation-order-number');
  }

  async open(): Promise<void> {
    await this.goto('/checkout');
    await this.root.waitFor();
  }

  async submit(details: CheckoutDetails): Promise<void> {
    await this.byTestId('shipping-name-input').fill(details.shippingName);
    await this.byTestId('shipping-address-input').fill(details.shippingAddress);
    await this.byTestId('card-number-input').fill(details.card.number);
    await this.byTestId('card-expiry-input').fill(details.card.expiry);
    await this.byTestId('card-cvc-input').fill(details.card.cvc);
    await this.byTestId('place-order-button').click();
  }
}
