package com.pojects.lovable_clone.controller;


import com.pojects.lovable_clone.dto.subscription.*;
import com.pojects.lovable_clone.service.PlanService;
import com.pojects.lovable_clone.service.SubscriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequiredArgsConstructor
public class BillingController {
    private  final PlanService planService;
    private  final SubscriptionService subscriptionService;

    @GetMapping("/api/plans")
    public ResponseEntity<List<PlanResponse>> getAllPlans(){
     return ResponseEntity.ok(planService.getAllActivePlans());
    }
    @GetMapping("/api/me/subscription")
    public ResponseEntity<List<SubscriptionResponse>> getMySubscription(){
        Long userId=1L;
     return ResponseEntity.ok(subscriptionService.getCurrentSubscription(userId));
    }
    @PostMapping("/api/stripe/checkout")
    public ResponseEntity<CheckoutResponse> createCheckoutResponse(
            @RequestBody CheckoutRequest request
            ){
        long userId =1L;
        return ResponseEntity.ok(subscriptionService.createCheckoutSesionUrl(request,userId));

    } @PostMapping("/api/stripe/portal")
    public ResponseEntity<PortalResponse> openCustomerPortal(){
        long userId =1L;
        return ResponseEntity.ok(subscriptionService.openCustomerPortal(userId));

    }


}
