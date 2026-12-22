package com.codecourse.store.services;

import com.codecourse.store.entities.Order;

public interface PaymentGateway {
    CheckoutSession createCheckoutSession(Order order);
}
