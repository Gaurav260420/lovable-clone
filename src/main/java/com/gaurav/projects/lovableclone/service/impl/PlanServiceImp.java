package com.gaurav.projects.lovableclone.service.impl;

import com.gaurav.projects.lovableclone.dto.subscription.PlanResponse;
import com.gaurav.projects.lovableclone.service.PlanService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class PlanServiceImp implements PlanService {
    @Override
    public List<PlanResponse> getAllActivePlans() {
        return List.of();
    }
}
