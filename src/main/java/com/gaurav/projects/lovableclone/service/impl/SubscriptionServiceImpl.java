package com.gaurav.projects.lovableclone.service.impl;

import com.gaurav.projects.lovableclone.dto.subscription.CheckoutRequest;
import com.gaurav.projects.lovableclone.dto.subscription.CheckoutResponse;
import com.gaurav.projects.lovableclone.dto.subscription.PortalResponse;
import com.gaurav.projects.lovableclone.dto.subscription.SubscriptionResponse;
import com.gaurav.projects.lovableclone.entity.Plan;
import com.gaurav.projects.lovableclone.entity.Subscription;
import com.gaurav.projects.lovableclone.entity.User;
import com.gaurav.projects.lovableclone.enums.SubscriptionStatus;
import com.gaurav.projects.lovableclone.error.ResourceNotFoundException;
import com.gaurav.projects.lovableclone.mapper.SubscriptionMappper;
import com.gaurav.projects.lovableclone.repository.PlanRepo;
import com.gaurav.projects.lovableclone.repository.ProjectMemberRepo;
import com.gaurav.projects.lovableclone.repository.SubscriptionRepo;
import com.gaurav.projects.lovableclone.repository.UserRepo;
import com.gaurav.projects.lovableclone.security.AuthUtil;
import com.gaurav.projects.lovableclone.service.SubscriptionService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Set;

@Service
@Slf4j
@RequiredArgsConstructor
public class SubscriptionServiceImpl implements SubscriptionService {
    private final AuthUtil authUtil;
    private final SubscriptionRepo subscriptionRepo;
    private final SubscriptionMappper subscriptionMappper;
    private final UserRepo userRepo;
    private final PlanRepo planRepo;
    private final ProjectMemberRepo projectMemberRepo;

    private final Integer FREE_TIER_PROJECT_ALLOWED = 100;


    @Override
    public SubscriptionResponse getCurrentSubscription() {
        Long userId = authUtil.currentUserId();

        var currentSubscription =  subscriptionRepo.findByUserIdAndStatusIn(userId, Set.of(
                SubscriptionStatus.ACTIVE,SubscriptionStatus.PAST_DUE,
                SubscriptionStatus.TRIALING
        )).orElse( new Subscription());
        return subscriptionMappper.toSubscriptionResponse(currentSubscription);
    }


    @Override
    public void activateSubscription(Long userId, Long planId, String subscriptionId, String customerId) {
        boolean exists = subscriptionRepo.existsByStripeSubscriptionId(subscriptionId);
        if(exists) return;

        User user = getUser(userId);
        Plan plan = getPlan(planId);

        Subscription subscription = Subscription.builder()
                .user(user)
                .plan(plan)
                .stripeSubscriptionId(subscriptionId)
                .status(SubscriptionStatus.INCOMPLETE)
                .build();

        subscriptionRepo.save(subscription);


    }

    @Override
    @Transactional
    public void updateSubscription(String gatewaySubscriptionId, SubscriptionStatus status, Instant periodStart, Instant periodEnd, Boolean cancelAtPeriodEnd, Long planId) {
        Subscription subscription = getSubscription(gatewaySubscriptionId);
        Boolean hasSubscriptionUpdated = false;
        if(status != null && status != subscription.getStatus()){
            subscription.setStatus(status);
            hasSubscriptionUpdated = true;
        }
        if(periodStart != null && !periodStart.equals(subscription.getCurrentPeriodStart())){
            subscription.setCurrentPeriodStart(periodStart);
            hasSubscriptionUpdated = true;
        }
        if(periodEnd != null && !periodEnd.equals(subscription.getCurrentPeriodEnd())){
            subscription.setCurrentPeriodEnd(periodEnd);
            hasSubscriptionUpdated = true;
        }
        if(cancelAtPeriodEnd != null && cancelAtPeriodEnd != subscription.getCancelAtPeriodEnd()){
            subscription.setCancelAtPeriodEnd(cancelAtPeriodEnd);
            hasSubscriptionUpdated = true;
        }
        if(planId != null && !subscription.getPlan().equals(planId)){
            Plan plan = getPlan(planId);
            subscription.setPlan(plan);
            hasSubscriptionUpdated = true;
        }

        if(hasSubscriptionUpdated){
            log.debug("Subscription has been updated: {}",gatewaySubscriptionId);
            subscriptionRepo.save(subscription);
        }
    }

    @Override
    public void cancelSubscription(String gatewaySubscriptionId) {
        Subscription subscription = getSubscription(gatewaySubscriptionId);
        subscription.setStatus(SubscriptionStatus.CANCELLED);
        subscriptionRepo.save(subscription);

    }
    @Override
    public void renewSubscriptionPeriod(String gatewaySubscriptionId, Instant periodStart, Instant periodEnd) {
        Subscription subscription = getSubscription(gatewaySubscriptionId);
        Instant newStart = periodStart != null ? periodStart : subscription.getCurrentPeriodEnd();
        subscription.setCurrentPeriodStart(newStart);
        subscription.setCurrentPeriodEnd(periodEnd);

        if(subscription.getStatus() == SubscriptionStatus.PAST_DUE || subscription.getStatus() == SubscriptionStatus.INCOMPLETE){
            subscription.setStatus(SubscriptionStatus.ACTIVE);
        }
        subscriptionRepo.save(subscription);
    }
    @Override
    public void markSubscriptionPastDue(String gatewaySubscriptionId) {
        Subscription subscription = getSubscription(gatewaySubscriptionId);
        if(subscription.getStatus() == SubscriptionStatus.PAST_DUE){
            log.debug("Subscription is already past due, gatewaySubscriptionId: {}",gatewaySubscriptionId);
        }
        subscription.setStatus(SubscriptionStatus.PAST_DUE);
        subscriptionRepo.save(subscription);
        //Notify User Via Email
    }


    @Override
    public boolean canCreateNewProject() {
        Long userId = authUtil.currentUserId();
        SubscriptionResponse currentSubcription = getCurrentSubscription();
        int countOfOwnedProject = projectMemberRepo.countProjectOwnedByUser(userId);
        if(currentSubcription.plan() == null){
            return countOfOwnedProject < FREE_TIER_PROJECT_ALLOWED;

        }
        return countOfOwnedProject < currentSubcription.plan().maxProjects();
    }

    private User getUser(Long userId){
        return userRepo.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User",userId.toString()));
    }

    private Plan getPlan(Long planId){
        return planRepo.findById(planId).orElseThrow(()->new ResourceNotFoundException("Plan",planId.toString()));
    }
    private Subscription getSubscription(String gatewaySubscriptionId){
        return subscriptionRepo.findByStripeSubscriptionId(gatewaySubscriptionId)
                .orElseThrow(()-> new ResourceNotFoundException("Subscription",gatewaySubscriptionId));

    }




}
