package com.banglagym.gym.repository;

import com.banglagym.gym.model.PaymentRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PaymentRepository extends JpaRepository<PaymentRecord, String> {
    List<PaymentRecord> findByGymId(Long gymId);
    List<PaymentRecord> findByGymIdAndMemberId(Long gymId, String memberId);
}
