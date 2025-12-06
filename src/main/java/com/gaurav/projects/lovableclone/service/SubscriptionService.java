package com.gaurav.projects.lovableclone.service;

import com.gaurav.projects.lovableclone.dto.subscription.CheckoutRequest;
import com.gaurav.projects.lovableclone.dto.subscription.CheckoutResponse;
import com.gaurav.projects.lovableclone.dto.subscription.PortalResponse;
import com.gaurav.projects.lovableclone.dto.subscription.SubscriptionResponse;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

@Service
public interface SubscriptionService {

    SubscriptionResponse getCurrentSubscription(Long userId);

    CheckoutResponse createCheckoutSessionUrl(CheckoutRequest request, Long userId);

     PortalResponse openCustomerPortal(Long userId);
}
