// PlanService.java
package com.example.mobileplan.service;

import com.example.mobileplan.dto.PlanResponse;
import com.example.mobileplan.entity.Plan;
import com.example.mobileplan.repository.PlanRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PlanService {

    private final PlanRepository planRepository;

    // constructor injection
    public PlanService(PlanRepository planRepository) {
        this.planRepository = planRepository;
    }

    public List<PlanResponse> getAllPlans() {
        List<Plan> plans = planRepository.findAll();
        return plans.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public PlanResponse getPlanById(Long id) {
        Plan plan = planRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Plan not found with id " + id));
        return toDto(plan);
    }

    private PlanResponse toDto(Plan plan) {
        PlanResponse dto = new PlanResponse();
        dto.setId(plan.getId());
        dto.setName(plan.getName());
        dto.setDataLimitGb(plan.getDataLimitGb());
        dto.setVoiceMinutes(plan.getVoiceMinutes());
        dto.setSmsCount(plan.getSmsCount());
        dto.setPrice(plan.getPrice());
        dto.setValidityDays(plan.getValidityDays());
        dto.setPromotional(plan.getPromotional());
        return dto;
    }
}
