package com.pojects.lovable_clone.service.impl;

import com.pojects.lovable_clone.dto.subscription.PlanLimitResponse;
import com.pojects.lovable_clone.dto.subscription.UsageTodayResponse;
import com.pojects.lovable_clone.service.UsageService;
import org.springframework.stereotype.Service;

@Service
public class UsageServiceImpl implements UsageService {
    @Override
    public UsageTodayResponse getTodayUsageOfUser(Long userId) {
        return null;
    }

    @Override
    public PlanLimitResponse getCurrentSubscriptionOfUser(Long userId) {
        return null;
    }
}
