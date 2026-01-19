// PlanController.java
package com.example.mobileplan.controller;

import com.example.mobileplan.dto.PlanResponse;
import com.example.mobileplan.service.PlanService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/plans")
@CrossOrigin(origins = "*")
public class PlanController {

    private final PlanService planService;

    // constructor injection
    public PlanController(PlanService planService) {
        this.planService = planService;
    }

    @GetMapping
    public List<PlanResponse> getAllPlans() {
        return planService.getAllPlans();
    }

    @GetMapping("/{id}")
    public PlanResponse getPlan(@PathVariable Long id) {
        return planService.getPlanById(id);
    }
}
