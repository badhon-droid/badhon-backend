package com.banglagym.gym.repository;

import com.banglagym.gym.model.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface MemberRepository extends JpaRepository<Member, String> {
    List<Member> findByGymId(Long gymId);
    List<Member> findByGymIdAndStatus(Long gymId, String status);
    Optional<Member> findByIdAndGymId(String id, Long gymId);
}
