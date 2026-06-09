package com.banglagym.gym.repository;

import com.banglagym.gym.model.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ExpenseRepository extends JpaRepository<Expense, String> {
    List<Expense> findByGymIdOrderByDateDesc(Long gymId);
    Optional<Expense> findByIdAndGymId(String id, Long gymId);
}
