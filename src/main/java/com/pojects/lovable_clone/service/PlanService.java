package com.pojects.lovable_clone.service;

import com.pojects.lovable_clone.dto.subscription.PlanResponse;

import java.util.List;

public interface PlanService  {
    List<PlanResponse> getAllActivePlans();
}
