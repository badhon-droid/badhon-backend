package com.banglagym.gym.controller;

import com.banglagym.gym.model.SalaryPayment;
import com.banglagym.gym.security.AuthUser;
import com.banglagym.gym.service.SalaryService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class SalaryController {

    private final SalaryService salaryService;

    public SalaryController(SalaryService salaryService) {
        this.salaryService = salaryService;
    }

    @GetMapping("/trainers/{id}/salary")
    public List<SalaryPayment> list(@AuthenticationPrincipal AuthUser user, @PathVariable String id) {
        return salaryService.list(user.gymId(), id);
    }

    @PostMapping("/salary")
    public SalaryPayment create(@AuthenticationPrincipal AuthUser user, @RequestBody SalaryPayment record) {
        return salaryService.create(user.gymId(), record);
    }
}
