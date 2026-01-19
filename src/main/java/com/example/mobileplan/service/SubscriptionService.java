// SubscriptionService.java
package com.example.mobileplan.service;

import com.example.mobileplan.dto.CurrentSubscriptionResponse;
import com.example.mobileplan.entity.Subscription;
import com.example.mobileplan.entity.User;
import com.example.mobileplan.repository.SubscriptionRepository;
import com.example.mobileplan.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class SubscriptionService {

    private final SubscriptionRepository subscriptionRepository;
    private final UserRepository userRepository;

    public SubscriptionService(SubscriptionRepository subscriptionRepository,
                               UserRepository userRepository) {
        this.subscriptionRepository = subscriptionRepository;
        this.userRepository = userRepository;
    }

    public CurrentSubscriptionResponse getCurrentSubscription(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id " + userId));

        Subscription sub = subscriptionRepository
                .findByUserAndStatus(user, "ACTIVE")
                .orElseThrow(() -> new RuntimeException("Active subscription not found for user " + userId));

        CurrentSubscriptionResponse response = new CurrentSubscriptionResponse();
        response.setSubscriptionId(sub.getId());
        response.setPlanId(sub.getCurrentPlan().getId());
        response.setPlanName(sub.getCurrentPlan().getName());
        response.setDataLimitGb(sub.getCurrentPlan().getDataLimitGb());
        response.setVoiceMinutes(sub.getCurrentPlan().getVoiceMinutes());
        response.setSmsCount(sub.getCurrentPlan().getSmsCount());
        response.setPrice(sub.getCurrentPlan().getPrice());
        response.setValidityDays(sub.getCurrentPlan().getValidityDays());
        response.setStatus(sub.getStatus());
        return response;
    }
}
