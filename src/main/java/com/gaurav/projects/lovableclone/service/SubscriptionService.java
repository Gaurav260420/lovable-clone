package com.gaurav.projects.lovableclone.service;

import com.gaurav.projects.lovableclone.dto.subscription.CheckoutRequest;
import com.gaurav.projects.lovableclone.dto.subscription.CheckoutResponse;
import com.gaurav.projects.lovableclone.dto.subscription.PortalResponse;
import com.gaurav.projects.lovableclone.dto.subscription.SubscriptionResponse;
import com.gaurav.projects.lovableclone.enums.SubscriptionStatus;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public interface SubscriptionService {

    SubscriptionResponse getCurrentSubscription(Long userId);


    void activateSubscription(Long userId, Long planId, String subscriptionId, String customerId);

    void updateSubscription(String id, SubscriptionStatus status, Instant periodStart, Instant periodEnd, Boolean cancelAtPeriodEnd, Long planId);
}
