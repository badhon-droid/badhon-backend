package com.banglagym.gym.repository;

import com.banglagym.gym.model.Trainer;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface TrainerRepository extends JpaRepository<Trainer, String> {
    List<Trainer> findByGymId(Long gymId);
    Optional<Trainer> findByIdAndGymId(String id, Long gymId);
}
