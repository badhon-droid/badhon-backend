package com.banglagym.gym.controller;

import com.banglagym.gym.dto.DashboardSummary;
import com.banglagym.gym.security.AuthUser;
import com.banglagym.gym.service.DashboardService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping
    public DashboardSummary summary(@AuthenticationPrincipal AuthUser user) {
        return dashboardService.summary(user.gymId());
    }
}
