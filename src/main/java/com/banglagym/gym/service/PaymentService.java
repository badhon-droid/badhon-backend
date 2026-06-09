package com.banglagym.gym.service;

import com.banglagym.gym.dto.AssignPlanRequest;
import com.banglagym.gym.dto.RenewPlanRequest;
import com.banglagym.gym.model.Member;
import com.banglagym.gym.model.MembershipPlan;
import com.banglagym.gym.model.PaymentRecord;
import com.banglagym.gym.repository.MemberRepository;
import com.banglagym.gym.repository.MembershipPlanRepository;
import com.banglagym.gym.repository.PaymentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final MemberRepository memberRepository;
    private final MembershipPlanRepository planRepository;

    public PaymentService(PaymentRepository paymentRepository,
                          MemberRepository memberRepository,
                          MembershipPlanRepository planRepository) {
        this.paymentRepository = paymentRepository;
        this.memberRepository = memberRepository;
        this.planRepository = planRepository;
    }

    public List<PaymentRecord> list(Long gymId, String memberId) {
        if (memberId == null || memberId.isBlank()) {
            return paymentRepository.findByGymId(gymId);
        }
        return paymentRepository.findByGymIdAndMemberId(gymId, memberId);
    }

    @Transactional
    public Member assign(Long gymId, AssignPlanRequest req) {
        return applyPlan(gymId, req.memberId(), req.planId(), req.paymentAmount(),
                req.paymentMethod() == null ? null : req.paymentMethod(), false);
    }

    @Transactional
    public Member renew(Long gymId, RenewPlanRequest req) {
        return applyPlan(gymId, req.memberId(), req.planId(), req.paymentAmount(),
                req.paymentMethod() == null ? null : req.paymentMethod(), true);
    }

    private Member applyPlan(Long gymId, String memberId, String planId, long amount,
                             com.banglagym.gym.model.PaymentMethod method, boolean renew) {
        Member member = memberRepository.findByIdAndGymId(memberId, gymId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Member not found."));
        MembershipPlan plan = planRepository.findByIdAndGymId(planId, gymId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Plan not found."));

        // For a renewal, extend from the current expiry if it is still in the future.
        LocalDate base = LocalDate.now();
        if (renew && member.getExpiryDate() != null && !member.getExpiryDate().isBlank()) {
            try {
                LocalDate current = LocalDate.parse(member.getExpiryDate());
                if (current.isAfter(base)) {
                    base = current;
                }
            } catch (Exception ignored) {
                // bad/old date format -> just use today
            }
        }
        LocalDate expiry = base.plusMonths(plan.getDurationMonths());

        member.setCurrentPlanId(plan.getId());
        member.setStatus("Active");
        member.setExpiryDate(expiry.toString());
        memberRepository.save(member);

        PaymentRecord payment = new PaymentRecord();
        payment.setId(UUID.randomUUID().toString());
        payment.setGymId(gymId);
        payment.setMemberId(member.getId());
        payment.setMemberName(member.getFullName());
        payment.setAmount(amount);
        payment.setPaymentMethod(method);
        payment.setDate(LocalDate.now().toString());
        payment.setPlanName(plan.getName());
        paymentRepository.save(payment);

        return member;
    }
}
