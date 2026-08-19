package com.pojects.lovable_clone.service;

import com.pojects.lovable_clone.dto.subscription.CheckoutRequest;
import com.pojects.lovable_clone.dto.subscription.CheckoutResponse;
import com.pojects.lovable_clone.dto.subscription.PortalResponse;
import com.pojects.lovable_clone.dto.subscription.SubscriptionResponse;

import java.util.List;

public interface SubscriptionService {
    List<SubscriptionResponse> getCurrentSubscription(Long userId);

    CheckoutResponse createCheckoutSesionUrl(CheckoutRequest request, long userId);

    PortalResponse openCustomerPortal(long userId);
}
