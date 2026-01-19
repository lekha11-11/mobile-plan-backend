// OrderService.java
package com.example.mobileplan.service;

import com.example.mobileplan.dto.OrderResponse;
import com.example.mobileplan.dto.PlanChangeRequest;
import com.example.mobileplan.entity.*;
import com.example.mobileplan.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
public class OrderService {

    private final UserRepository userRepository;
    private final PlanRepository planRepository;
    private final SubscriptionRepository subscriptionRepository;
    private final OrderRepository orderRepository;

    public OrderService(UserRepository userRepository,
                        PlanRepository planRepository,
                        SubscriptionRepository subscriptionRepository,
                        OrderRepository orderRepository) {
        this.userRepository = userRepository;
        this.planRepository = planRepository;
        this.subscriptionRepository = subscriptionRepository;
        this.orderRepository = orderRepository;
    }

    @Transactional
    public OrderResponse createPlanChangeOrder(PlanChangeRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found with id " + request.getUserId()));

        Subscription currentSub = subscriptionRepository
                .findByUserAndStatus(user, "ACTIVE")
                .orElseThrow(() -> new RuntimeException("Active subscription not found"));

        Plan newPlan = planRepository.findById(request.getNewPlanId())
                .orElseThrow(() -> new RuntimeException("New plan not found with id " + request.getNewPlanId()));

        Plan oldPlan = currentSub.getCurrentPlan();

        Order order = new Order();
        order.setType("PLAN_CHANGE");
        order.setUser(user);
        order.setOldPlan(oldPlan);
        order.setNewPlan(newPlan);
        order.setAmount(newPlan.getPrice());
        order.setStatus("COMPLETED");
        order.setCreatedAt(LocalDateTime.now());
        order.setCompletedAt(LocalDateTime.now());

        order = orderRepository.save(order);

        currentSub.setCurrentPlan(newPlan);
        currentSub.setStartDate(LocalDate.now());
        currentSub.setEndDate(LocalDate.now().plusDays(newPlan.getValidityDays()));
        subscriptionRepository.save(currentSub);

        return toDto(order);
    }

    public OrderResponse getOrder(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found with id " + orderId));
        return toDto(order);
    }

    private OrderResponse toDto(Order order) {
        OrderResponse dto = new OrderResponse();
        dto.setOrderId(order.getId());
        dto.setType(order.getType());
        dto.setStatus(order.getStatus());
        dto.setAmount(order.getAmount());
        dto.setOldPlanId(order.getOldPlan() != null ? order.getOldPlan().getId() : null);
        dto.setNewPlanId(order.getNewPlan() != null ? order.getNewPlan().getId() : null);
        dto.setCreatedAt(order.getCreatedAt());
        dto.setCompletedAt(order.getCompletedAt());
        return dto;
    }
}
