package com.banglagym.gym.controller;

import com.banglagym.gym.dto.AssignPlanRequest;
import com.banglagym.gym.dto.RenewPlanRequest;
import com.banglagym.gym.model.Member;
import com.banglagym.gym.model.PaymentRecord;
import com.banglagym.gym.security.AuthUser;
import com.banglagym.gym.service.PaymentService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @GetMapping("/payments")
    public List<PaymentRecord> payments(@AuthenticationPrincipal AuthUser user,
                                        @RequestParam(value = "memberId", required = false) String memberId) {
        return paymentService.list(user.gymId(), memberId);
    }

    @PostMapping("/membership/assign")
    public Member assign(@AuthenticationPrincipal AuthUser user, @RequestBody AssignPlanRequest request) {
        return paymentService.assign(user.gymId(), request);
    }

    @PostMapping("/membership/renew")
    public Member renew(@AuthenticationPrincipal AuthUser user, @RequestBody RenewPlanRequest request) {
        return paymentService.renew(user.gymId(), request);
    }
}
