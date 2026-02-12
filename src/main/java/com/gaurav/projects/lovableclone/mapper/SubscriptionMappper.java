package com.gaurav.projects.lovableclone.mapper;

import com.gaurav.projects.lovableclone.dto.subscription.PlanResponse;
import com.gaurav.projects.lovableclone.dto.subscription.SubscriptionResponse;
import com.gaurav.projects.lovableclone.entity.Plan;
import com.gaurav.projects.lovableclone.entity.Subscription;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SubscriptionMappper{
    SubscriptionResponse toSubscriptionResponse(Subscription subscription);
    PlanResponse toPlanResponse(Plan plan);
}

