package com.pojects.lovable_clone.service;

import com.pojects.lovable_clone.dto.subscription.PlanLimitResponse;
import com.pojects.lovable_clone.dto.subscription.UsageTodayResponse;

public interface UsageService {
    UsageTodayResponse getTodayUsageOfUser(Long userId);

    PlanLimitResponse getCurrentSubscriptionOfUser(Long userId);
}
