package com.gaurav.projects.lovableclone.controller;

import com.gaurav.projects.lovableclone.dto.subscription.*;
import com.gaurav.projects.lovableclone.service.PaymentProcessor;
import com.gaurav.projects.lovableclone.service.PlanService;
import com.gaurav.projects.lovableclone.service.SubscriptionService;
import com.stripe.exception.SignatureVerificationException;
import com.stripe.model.Event;
import com.stripe.model.EventDataObjectDeserializer;
import com.stripe.model.StripeObject;
import com.stripe.model.checkout.Session;
import com.stripe.net.Webhook;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@Slf4j
public class BillingController {
    private final PlanService planService;
    private final SubscriptionService subscriptionService;
    private final PaymentProcessor paymentProcessor;

    @Value("${stripe.webhook.secret}")
    String webhookSecret;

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

    @PostMapping("/webhooks/payment")
    public ResponseEntity<String> handlePaymentWebhooks(@RequestBody String payload, @RequestHeader("Stripe-Signature") String signHeader){
        try {
            Event event = Webhook.constructEvent(payload,signHeader,webhookSecret);
            EventDataObjectDeserializer deserializer = event.getDataObjectDeserializer();
            StripeObject stripeObject = null;
            if(deserializer.getObject().isPresent()){
                stripeObject = deserializer.getObject().get();
            }else{
                try {
                    stripeObject = deserializer.deserializeUnsafe();
                    if(stripeObject == null){
                        log.warn("Failed to deserialize webhook object for evenr: {}",event.getType());
                        return ResponseEntity.ok().build();
                    }

                }catch (Exception e){
                    log.error("Unsafe to deserialize object for event {}: {}",event.getType(),e.getMessage());
                    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Deserialization failed");
                }
            }

            Map<String,String> metadata = new HashMap<>();
            if(stripeObject instanceof Session session){
                metadata = session.getMetadata();
            }
            paymentProcessor.handleWebhookEvent(event.getType(),stripeObject,metadata);
            return ResponseEntity.ok().build();


        } catch (SignatureVerificationException e) {
            throw new RuntimeException(e);
        }
    }


}
