package com.banglagym.gym.dto;

import com.banglagym.gym.model.PaymentMethod;

public record AssignPlanRequest(
        String memberId,
        String planId,
        long paymentAmount,
        PaymentMethod paymentMethod
) {}
