// SubscriptionController.java
package com.example.mobileplan.controller;

import com.example.mobileplan.dto.CurrentSubscriptionResponse;
import com.example.mobileplan.service.SubscriptionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/subscriptions")
@CrossOrigin(origins = "*")
public class SubscriptionController {

    private final SubscriptionService subscriptionService;

    public SubscriptionController(SubscriptionService subscriptionService) {
        this.subscriptionService = subscriptionService;
    }

    @GetMapping("/{userId}/current")
    public CurrentSubscriptionResponse getCurrentSubscription(@PathVariable Long userId) {
        return subscriptionService.getCurrentSubscription(userId);
    }
}
