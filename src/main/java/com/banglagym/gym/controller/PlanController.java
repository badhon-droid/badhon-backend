package com.banglagym.gym.controller;

import com.banglagym.gym.model.MembershipPlan;
import com.banglagym.gym.security.AuthUser;
import com.banglagym.gym.service.PlanService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/plans")
public class PlanController {

    private final PlanService planService;

    public PlanController(PlanService planService) {
        this.planService = planService;
    }

    @GetMapping
    public List<MembershipPlan> all(@AuthenticationPrincipal AuthUser user) {
        return planService.list(user.gymId());
    }

    @PostMapping
    public MembershipPlan create(@AuthenticationPrincipal AuthUser user, @RequestBody MembershipPlan plan) {
        return planService.create(user.gymId(), plan);
    }
}
