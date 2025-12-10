package com.gaurav.projects.lovableclone.service.impl;

import com.gaurav.projects.lovableclone.dto.subscription.PlanLimitsResponse;
import com.gaurav.projects.lovableclone.dto.subscription.UsageTodayResponse;
import com.gaurav.projects.lovableclone.service.UsageService;
import org.springframework.stereotype.Service;

@Service
public class UsageServiceImpl implements UsageService {
    @Override
    public UsageTodayResponse getTodayUsageOfUser(Long userId) {
        return null;
    }

    @Override
    public PlanLimitsResponse getCurrentSubscriptionLimits(Long userId) {
        return null;
    }
}
