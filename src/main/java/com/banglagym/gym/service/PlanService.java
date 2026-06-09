package com.banglagym.gym.service;

import com.banglagym.gym.model.MembershipPlan;
import com.banglagym.gym.repository.MembershipPlanRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
public class PlanService {

    private final MembershipPlanRepository planRepository;

    public PlanService(MembershipPlanRepository planRepository) {
        this.planRepository = planRepository;
    }

    public List<MembershipPlan> list(Long gymId) {
        return planRepository.findByGymId(gymId);
    }

    public MembershipPlan create(Long gymId, MembershipPlan incoming) {
        if (incoming.getName() == null || incoming.getName().trim().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Plan name is required.");
        }
        incoming.setId(UUID.randomUUID().toString());
        incoming.setGymId(gymId);
        return planRepository.save(incoming);
    }
}
