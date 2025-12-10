package com.gaurav.projects.lovableclone.service;

import com.gaurav.projects.lovableclone.dto.subscription.PlanLimitsResponse;
import com.gaurav.projects.lovableclone.dto.subscription.UsageTodayResponse;
import org.springframework.stereotype.Service;

@Service
public interface UsageService {

     UsageTodayResponse getTodayUsageOfUser(Long userId);

     PlanLimitsResponse getCurrentSubscriptionLimits(Long userId);
}
