// OrderController.java
package com.example.mobileplan.controller;

import com.example.mobileplan.dto.OrderResponse;
import com.example.mobileplan.dto.PlanChangeRequest;
import com.example.mobileplan.service.OrderService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
@CrossOrigin(origins = "*")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/plan-change")
    public OrderResponse createPlanChangeOrder(@RequestBody PlanChangeRequest request) {
        return orderService.createPlanChangeOrder(request);
    }

    @GetMapping("/{id}")
    public OrderResponse getOrder(@PathVariable Long id) {
        return orderService.getOrder(id);
    }
}
