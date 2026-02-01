package com.gaurav.projects.lovableclone.service.impl;

import com.gaurav.projects.lovableclone.dto.subscription.CheckoutRequest;
import com.gaurav.projects.lovableclone.dto.subscription.CheckoutResponse;
import com.gaurav.projects.lovableclone.dto.subscription.PortalResponse;
import com.gaurav.projects.lovableclone.entity.Plan;
import com.gaurav.projects.lovableclone.entity.User;
import com.gaurav.projects.lovableclone.error.ResourceNotFoundException;
import com.gaurav.projects.lovableclone.repository.PlanRepo;
import com.gaurav.projects.lovableclone.repository.UserRepo;
import com.gaurav.projects.lovableclone.security.AuthUtil;
import com.gaurav.projects.lovableclone.service.PaymentProcessor;
import com.stripe.exception.StripeException;
import com.stripe.model.StripeObject;
import com.stripe.model.checkout.Session;
import com.stripe.param.checkout.SessionCreateParams;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@Slf4j
@RequiredArgsConstructor
public class StripePaymentProcessor implements PaymentProcessor {
    private final AuthUtil authUtil;
    private final PlanRepo planRepo;
    private final UserRepo userRepo;
    @Value("${client.url}")
    private String frontendUrl;
    @Override
    public CheckoutResponse createCheckoutSessionUrl(CheckoutRequest request)  {
        Plan plan= planRepo.findById(request.planId()).orElseThrow(() -> new ResourceNotFoundException("Plan", request.planId().toString()));
        Long userId =authUtil.currentUserId();
        log.info("Stripe ID from DB = '{}'", plan.getStripePriceId());

        User user = userRepo.findById(userId).orElseThrow(() ->
                new ResourceNotFoundException("user", userId.toString()));

        var params = SessionCreateParams.builder()
                .addLineItem(
                        SessionCreateParams.LineItem.builder().setPrice(plan.getStripePriceId().trim()).setQuantity(1L).build())
                .setMode(SessionCreateParams.Mode.SUBSCRIPTION)
                .setSubscriptionData(
                        new SessionCreateParams.SubscriptionData.Builder()
                                .setBillingMode(SessionCreateParams.SubscriptionData.BillingMode.builder()
                                        .setType(SessionCreateParams.SubscriptionData.BillingMode.Type.FLEXIBLE)
                                        .build())
                                .build()
                )
                .setSuccessUrl(frontendUrl+"/success.html?session_id={CHECKOUT_SESSION_ID}")
                .setCancelUrl(frontendUrl + "/cancel.html")
                .putMetadata("user_id",userId.toString())
                .putMetadata("plan_id",plan.getId().toString());
        try{
            String stripeCaustomerId = user.getStripeCustomerId();
            if(stripeCaustomerId == null || stripeCaustomerId.isBlank()){
                params.setCustomerEmail(user.getUsername());
            }else{
                params.setCustomer(stripeCaustomerId);
            }
            Session session = Session.create(params.build());
            log.info("session : {}",session);
            return  new CheckoutResponse(session.getUrl());
        }catch (StripeException e){
            throw new RuntimeException();
        }
    }

    @Override
    public PortalResponse openCustomerPortal(Long userId) {
        return null;
    }

    @Override
    public void handleWebhookEvent(String type, StripeObject stripeObject, Map<String, String> metadata) {
        log.info("type");

    }
}
