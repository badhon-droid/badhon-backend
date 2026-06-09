package com.banglagym.gym.dto;

import com.banglagym.gym.model.PaymentMethod;

public record RenewPlanRequest(
        String memberId,
        String planId,
        long paymentAmount,
        PaymentMethod paymentMethod
) {}
