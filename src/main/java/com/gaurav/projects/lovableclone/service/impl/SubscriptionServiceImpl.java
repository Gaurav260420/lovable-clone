package com.gaurav.projects.lovableclone.service.impl;

import com.gaurav.projects.lovableclone.dto.subscription.CheckoutRequest;
import com.gaurav.projects.lovableclone.dto.subscription.CheckoutResponse;
import com.gaurav.projects.lovableclone.dto.subscription.PortalResponse;
import com.gaurav.projects.lovableclone.dto.subscription.SubscriptionResponse;
import com.gaurav.projects.lovableclone.enums.SubscriptionStatus;
import com.gaurav.projects.lovableclone.service.SubscriptionService;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class SubscriptionServiceImpl implements SubscriptionService {
    @Override
    public SubscriptionResponse getCurrentSubscription(Long userId) {
        return null;
    }

    @Override
    public void activateSubscription(Long userId, Long planId, String subscriptionId, String customerId) {

    }

    @Override
    public void updateSubscription(String id, SubscriptionStatus status, Instant periodStart, Instant periodEnd, Boolean cancelAtPeriodEnd, Long planId) {

    }
}
