package com.banglagym.gym.repository;

import com.banglagym.gym.model.MembershipPlan;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface MembershipPlanRepository extends JpaRepository<MembershipPlan, String> {
    List<MembershipPlan> findByGymId(Long gymId);
    Optional<MembershipPlan> findByIdAndGymId(String id, Long gymId);
}
