package com.banglagym.gym.repository;

import com.banglagym.gym.model.SalaryPayment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SalaryRepository extends JpaRepository<SalaryPayment, String> {
    List<SalaryPayment> findByGymIdAndTrainerIdOrderByDateDesc(Long gymId, String trainerId);
}
