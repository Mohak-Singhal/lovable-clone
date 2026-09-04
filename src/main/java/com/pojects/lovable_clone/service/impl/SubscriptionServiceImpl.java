package com.pojects.lovable_clone.service.impl;

import com.pojects.lovable_clone.dto.subscription.CheckoutRequest;
import com.pojects.lovable_clone.dto.subscription.CheckoutResponse;
import com.pojects.lovable_clone.dto.subscription.PortalResponse;
import com.pojects.lovable_clone.dto.subscription.SubscriptionResponse;
import com.pojects.lovable_clone.service.SubscriptionService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubscriptionServiceImpl implements SubscriptionService {
    @Override
    public List<SubscriptionResponse> getCurrentSubscription(Long userId) {
        return List.of();
    }

    @Override
    public CheckoutResponse createCheckoutSesionUrl(CheckoutRequest request, long userId) {
        return null;
    }

    @Override
    public PortalResponse openCustomerPortal(long userId) {
        return null;
    }
}
