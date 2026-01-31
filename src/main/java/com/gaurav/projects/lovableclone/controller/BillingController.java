package com.gaurav.projects.lovableclone.controller;

import com.gaurav.projects.lovableclone.dto.subscription.*;
import com.gaurav.projects.lovableclone.service.PaymentProcessor;
import com.gaurav.projects.lovableclone.service.PlanService;
import com.gaurav.projects.lovableclone.service.SubscriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class BillingController {
    private final PlanService planService;
    private final SubscriptionService subscriptionService;
    private final PaymentProcessor paymentProcessor;

    @GetMapping("/api/plans")
    public ResponseEntity<List<PlanResponse>> getAllPalns(){
        return ResponseEntity.ok(planService.getAllActivePlans());
    }

    @GetMapping("/api/subscription")
    public ResponseEntity<SubscriptionResponse> getAllSubscription(){
        Long userId = 1L;
        return ResponseEntity.ok(subscriptionService.getCurrentSubscription(userId));
    }

    @PostMapping("/api/payment/checkout")
    public ResponseEntity<CheckoutResponse> createCheckoutResponse(
            @RequestBody CheckoutRequest request
    )  {
        return ResponseEntity.status(HttpStatus.CREATED).body(paymentProcessor.createCheckoutSessionUrl(request));
    }

    @PostMapping("/api/payment/portal")
    public ResponseEntity<PortalResponse> openCustomerPortal(){
        Long userId = 1L;
        return ResponseEntity.ok(paymentProcessor.openCustomerPortal(userId));
    }



}
